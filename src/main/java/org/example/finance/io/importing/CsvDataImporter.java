package org.example.finance.io.importing;

import com.google.inject.Inject;
import org.example.finance.export.ExportData;
import org.example.finance.io.DataApplier;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvDataImporter extends AbstractDataImporter {
    @Inject
    public CsvDataImporter(DataApplier dataApplier) {
        super(dataApplier);
    }

    @Override
    protected ExportData parse(String path) throws IOException {
        ExportData data = new ExportData();
        List<String> lines = Files.readAllLines(new File(path).toPath(), StandardCharsets.UTF_8);
        String section = "";
        boolean header = true;
        for (String line : lines) {
            if (line.startsWith("[ACCOUNTS]")) { section = "ACCOUNTS"; header = true; continue; }
            if (line.startsWith("[CATEGORIES]")) { section = "CATEGORIES"; header = true; continue; }
            if (line.startsWith("[OPERATIONS]")) { section = "OPERATIONS"; header = true; continue; }
            if (header) { header = false; continue; }
            if (line.trim().isEmpty()) continue;
            String[] parts = parseCsvLine(line);
            if ("ACCOUNTS".equals(section) && parts.length >= 3) {
                data.accounts.add(new ExportData.AccountExport(parts[0], parts[1], Double.parseDouble(parts[2].trim())));
            } else if ("CATEGORIES".equals(section) && parts.length >= 3) {
                data.categories.add(new ExportData.CategoryExport(parts[0], parts[1], parts[2]));
            } else if ("OPERATIONS".equals(section) && parts.length >= 7) {
                ExportData.OperationExport op = new ExportData.OperationExport();
                op.id = parts[0];
                op.type = parts[1];
                op.bankAccountId = parts[2];
                op.amount = parts[3].isEmpty() ? BigDecimal.ZERO : new BigDecimal(parts[3].trim());
                op.date = parts[4].isEmpty() ? LocalDateTime.now() : LocalDateTime.parse(parts[4]);
                op.description = parts[5].isEmpty() ? null : parts[5];
                op.categoryId = parts[6];
                data.operations.add(op);
            }
        }
        return data;
    }

    private String[] parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ';' && !inQuotes) {
                result.add(current.toString().trim());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        result.add(current.toString().trim());
        return result.toArray(new String[0]);
    }
}

