package org.example.finance.io.importing;

import com.google.inject.Inject;

/**
 * Фабричный метод для получения импортера по формату.
 * Изолирует логику инициализации/выбора конкретной реализации.
 */
public class DataImporterFactory {
    private final CsvDataImporter csv;
    private final JsonDataImporter json;
    private final YamlDataImporter yaml;

    @Inject
    public DataImporterFactory(CsvDataImporter csv, JsonDataImporter json, YamlDataImporter yaml) {
        this.csv = csv;
        this.json = json;
        this.yaml = yaml;
    }

    public AbstractDataImporter create(String format) {
        if (format == null) {
            throw new IllegalArgumentException("Формат не задан");
        }
        switch (format.trim().toLowerCase()) {
            case "csv":
                return csv;
            case "json":
                return json;
            case "yaml":
                return yaml;
            default:
                throw new IllegalArgumentException("Неподдерживаемый формат: " + format);
        }
    }
}

