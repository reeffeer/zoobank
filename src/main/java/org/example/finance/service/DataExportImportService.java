package org.example.finance.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.inject.Inject;
import org.example.finance.domain.BankAccount;
import org.example.finance.domain.Category;
import org.example.finance.domain.Operation;
import org.example.finance.domain.OperationType;
import org.example.finance.export.ExportData;
import org.example.finance.repository.BankAccountRepository;
import org.example.finance.repository.CategoryRepository;
import org.example.finance.repository.OperationRepository;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Сервис экспорта и импорта данных в форматы CSV, YAML, JSON.
 */
public class DataExportImportService {
    private final BankAccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final OperationRepository operationRepository;

    private final ObjectMapper jsonMapper;
    private final ObjectMapper yamlMapper;

    @Inject
    public DataExportImportService(BankAccountRepository accountRepository,
                                   CategoryRepository categoryRepository,
                                   OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;
        this.jsonMapper = createObjectMapper();
        this.yamlMapper = new ObjectMapper(new YAMLFactory());
        yamlMapper.registerModule(new JavaTimeModule());
        yamlMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private static ObjectMapper createObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    public ExportData collectData() {
        ExportData data = new ExportData();
        for (BankAccount a : accountRepository.findAll()) {
            data.accounts.add(new ExportData.AccountExport(a.getId(), a.getName(), a.getBalance()));
        }
        for (Category c : categoryRepository.findAll()) {
            data.categories.add(new ExportData.CategoryExport(c.getId(), c.getType().name(), c.getName()));
        }
        for (Operation o : operationRepository.findAll()) {
            data.operations.add(new ExportData.OperationExport(
                    o.getId(), o.getType().name(), o.getBankAccountId(), o.getAmount(),
                    o.getDate(), o.getDescription(), o.getCategoryId()));
        }
        return data;
    }

    public void exportToJson(String path) throws IOException {
        jsonMapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), collectData());
    }

    public void exportToYaml(String path) throws IOException {
        yamlMapper.writeValue(new File(path), collectData());
    }

    public void exportToCsv(String path) throws IOException {
        ExportData data = collectData();
        StringBuilder sb = new StringBuilder();
        sb.append("[ACCOUNTS]\n");
        sb.append("id;name;balance\n");
        for (ExportData.AccountExport a : data.accounts) {
            sb.append(escapeCsv(a.id)).append(";").append(escapeCsv(a.name)).append(";").append(a.balance).append("\n");
        }
        sb.append("[CATEGORIES]\n");
        sb.append("id;type;name\n");
        for (ExportData.CategoryExport c : data.categories) {
            sb.append(escapeCsv(c.id)).append(";").append(escapeCsv(c.type)).append(";").append(escapeCsv(c.name)).append("\n");
        }
        sb.append("[OPERATIONS]\n");
        sb.append("id;type;bankAccountId;amount;date;description;categoryId\n");
        for (ExportData.OperationExport o : data.operations) {
            sb.append(escapeCsv(o.id)).append(";").append(escapeCsv(o.type)).append(";")
                    .append(escapeCsv(o.bankAccountId)).append(";").append(o.amount != null ? o.amount : "").append(";")
                    .append(o.date != null ? o.date.toString() : "").append(";")
                    .append(escapeCsv(o.description != null ? o.description : "")).append(";")
                    .append(escapeCsv(o.categoryId != null ? o.categoryId : "")).append("\n");
        }
        Files.write(new File(path).toPath(), sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    private static String escapeCsv(String s) {
        if (s == null) return "";
        if (s.contains(";") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    public void importFromJson(String path) throws IOException {
        ExportData data = jsonMapper.readValue(new File(path), ExportData.class);
        applyData(data);
    }

    public void importFromYaml(String path) throws IOException {
        ExportData data = yamlMapper.readValue(new File(path), ExportData.class);
        applyData(data);
    }

    public void importFromCsv(String path) throws IOException {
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
        applyData(data);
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

    private void applyData(ExportData data) {
        clearAll();
        for (ExportData.AccountExport a : data.accounts) {
            accountRepository.save(new BankAccount(a.id, a.name, a.balance));
        }
        for (ExportData.CategoryExport c : data.categories) {
            categoryRepository.save(new Category(c.id, OperationType.valueOf(c.type), c.name));
        }
        for (ExportData.OperationExport o : data.operations) {
            operationRepository.save(new Operation(o.id, OperationType.valueOf(o.type), o.bankAccountId,
                    o.amount != null ? o.amount : BigDecimal.ZERO, o.date != null ? o.date : LocalDateTime.now(),
                    o.categoryId, o.description));
        }
    }

    private void clearAll() {
        for (BankAccount a : new ArrayList<>(accountRepository.findAll())) {
            accountRepository.deleteById(a.getId());
        }
        for (Category c : new ArrayList<>(categoryRepository.findAll())) {
            categoryRepository.deleteById(c.getId());
        }
        for (Operation o : new ArrayList<>(operationRepository.findAll())) {
            operationRepository.deleteById(o.getId());
        }
    }
}
