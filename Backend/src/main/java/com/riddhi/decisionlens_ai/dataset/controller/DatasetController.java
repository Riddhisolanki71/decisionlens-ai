package com.riddhi.decisionlens_ai.dataset.controller;
import com.riddhi.decisionlens_ai.dataset.dto.DatasetUploadResponse;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import com.riddhi.decisionlens_ai.dataset.entity.Dataset;
import com.riddhi.decisionlens_ai.dataset.service.DatasetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/datasets")
public class DatasetController {

    private final DatasetService datasetService;
    @PostMapping("/upload")
    public DatasetUploadResponse uploadDataset(
            @RequestParam("file") MultipartFile file
    ) throws IOException, CsvValidationException {

        return datasetService.uploadDataset(file);
    }
    public DatasetController(DatasetService datasetService) {
        this.datasetService = datasetService;
    }

    @GetMapping
    public List<Dataset> getAllDatasets() {
        return datasetService.getAllDatasets();
    }

    @GetMapping("/{datasetId}")
    public Dataset getDatasetById(@PathVariable Long datasetId) {
        return datasetService.getDatasetById(datasetId);
    }

    @DeleteMapping("/{datasetId}")
    public Map<String, String> deleteDataset(@PathVariable Long datasetId) {
        datasetService.deleteDataset(datasetId);
        return Map.of("message", "Dataset deleted successfully.");
    }

}