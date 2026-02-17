package org.example.finance.service.impl;

import org.example.finance.service.IdGenerator;

import java.util.UUID;

/**
 * Генератор ID на основе UUID.
 */
public class UuidIdGenerator implements IdGenerator {
    @Override
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
