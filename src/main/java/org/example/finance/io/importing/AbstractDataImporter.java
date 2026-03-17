package org.example.finance.io.importing;

import com.google.inject.Inject;
import org.example.finance.export.ExportData;
import org.example.finance.io.DataApplier;

import java.io.IOException;

/**
 * Template Method для импорта данных.
 *
 * Отличается только этап парсинга (JSON/YAML/CSV),
 * а алгоритм применения данных — общий.
 */
public abstract class AbstractDataImporter {
    private final DataApplier dataApplier;

    @Inject
    protected AbstractDataImporter(DataApplier dataApplier) {
        this.dataApplier = dataApplier;
    }

    public final void importFrom(String path) throws IOException {
        ExportData data = parse(path);
        validate(data);
        dataApplier.apply(data);
    }

    protected abstract ExportData parse(String path) throws IOException;

    protected void validate(ExportData data) {
        if (data == null) {
            throw new IllegalArgumentException("Импорт: данные не прочитаны");
        }
        // При необходимости сюда можно добавить доменную валидацию.
    }
}

