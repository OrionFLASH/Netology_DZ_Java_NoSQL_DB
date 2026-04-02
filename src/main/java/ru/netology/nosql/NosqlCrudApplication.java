package ru.netology.nosql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа в учебное приложение.
 * Приложение демонстрирует базовые CRUD-операции для сущности пользователя,
 * хранящейся в MongoDB, с использованием Spring Data MongoDB.
 */
@SpringBootApplication
public class NosqlCrudApplication {

    public static void main(final String[] args) {
        SpringApplication.run(NosqlCrudApplication.class, args);
    }
}
