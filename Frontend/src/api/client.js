// Single source of truth for the backend base URL.
// Override at build/deploy time with VITE_API_BASE_URL if needed.
export const API_BASE_URL =
  import.meta.env.VITE_API_BASE_URL || 'http://localhost:8081/api'

/**
 * Thin wrapper around fetch that:
 * - prefixes every call with the API base URL
 * - parses JSON responses
 * - throws a readable Error (with the backend's message, if any) on failure
 *
 * Every api/*.js file should call this instead of calling fetch() directly,
 * so retries, auth headers, or logging only ever need to change in one place.
 */
export async function apiRequest(path, options = {}) {
  const url = `${API_BASE_URL}${path}`

  let response
  try {
    response = await fetch(url, {
      headers: {
        Accept: 'application/json',
        ...(options.body instanceof FormData
          ? {}
          : { 'Content-Type': 'application/json' }),
        ...options.headers,
      },
      ...options,
    })
  } catch (networkError) {
    throw new Error(
      `Could not reach the server at ${API_BASE_URL}. Is the backend running? (${networkError.message})`,
    )
  }

  // Some endpoints (e.g. POST insights/generate) may return 204 No Content.
  const contentType = response.headers.get('content-type') || ''
  const isJson = contentType.includes('application/json')
  const data = isJson ? await response.json().catch(() => null) : null

  if (!response.ok) {
    const message =
      (data && (data.message || data.error)) ||
      fallbackMessageFor(response.status)
    throw new Error(message)
  }

  return data
}

/**
 * The backend's GlobalExceptionHandler puts a real, specific message on
 * every 400/404 it raises deliberately (e.g. "Invalid CSV: row 3, column
 * 'price' must contain a numeric value."), so that's what gets shown
 * whenever it's present. This only kicks in for the cases the backend
 * didn't send a message for — most commonly an unhandled 500 — so the
 * user still sees something concise and human instead of a raw status
 * code or a stack trace.
 */
function fallbackMessageFor(status) {
  if (status === 400) return 'That request looks invalid. Please check your input and try again.'
  if (status === 404) return "That wasn't found — it may have been deleted."
  if (status >= 500) return 'Something went wrong on the server. Please try again in a moment.'
  return `Request failed with status ${status}.`
}
