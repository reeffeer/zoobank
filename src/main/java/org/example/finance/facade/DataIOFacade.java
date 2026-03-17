package org.example.finance.facade;

import com.google.inject.Inject;
import org.example.finance.io.importing.DataImporterFactory;
import org.example.finance.service.DataExportImportService;

import java.io.IOException;

/**
 * Фасад для операций импорта/экспорта.
 */
public class DataIOFacade {
    private final DataExportImportService exportService;
    private final DataImporterFactory importerFactory;

    @Inject
    public DataIOFacade(DataExportImportService exportService, DataImporterFactory importerFactory) {
        this.exportService = exportService;
        this.importerFactory = importerFactory;
    }

    public void exportTo(String format, String path) throws IOException {
        switch (format.toLowerCase()) {
            case "csv":
                exportService.exportToCsv(path);
                break;
            case "yaml":
                exportService.exportToYaml(path);
                break;
            case "json":
                exportService.exportToJson(path);
                break;
            default:
                throw new IllegalArgumentException("Формат должен быть csv, yaml или json.");
        }
    }

    public void importFrom(String format, String path) throws IOException {
        importerFactory.create(format).importFrom(path);
    }
}

