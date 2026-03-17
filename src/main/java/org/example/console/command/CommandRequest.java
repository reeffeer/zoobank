package org.example.console.command;

import java.util.Arrays;

public class CommandRequest {
    private final String raw;
    private final String[] parts;

    public CommandRequest(String raw) {
        this.raw = raw == null ? "" : raw;
        this.parts = this.raw.trim().isEmpty() ? new String[0] : this.raw.trim().split("\\s+");
    }

    public String raw() {
        return raw;
    }

    public String action() {
        return parts.length == 0 ? "" : parts[0].toLowerCase();
    }

    public String arg(int idx) {
        return parts.length > idx ? parts[idx] : null;
    }

    public String[] parts() {
        return Arrays.copyOf(parts, parts.length);
    }
}

