package org.example.finance.io.importing;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.inject.Inject;
import org.example.finance.export.ExportData;
import org.example.finance.io.DataApplier;

import java.io.File;
import java.io.IOException;

public class YamlDataImporter extends AbstractDataImporter {
    private final ObjectMapper mapper;

    @Inject
    public YamlDataImporter(DataApplier dataApplier) {
        super(dataApplier);
        this.mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Override
    protected ExportData parse(String path) throws IOException {
        return mapper.readValue(new File(path), ExportData.class);
    }
}

