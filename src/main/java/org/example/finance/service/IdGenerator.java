package org.example.finance.service;

/**
 * Генератор уникальных идентификаторов.
 * SRP: Отдельная ответственность — генерация ID.
 */
public interface IdGenerator {
    String generate();
}
