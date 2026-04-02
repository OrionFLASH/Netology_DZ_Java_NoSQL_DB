# Исходное задание Нетологии

Источник: [Домашнее задание к занятию «Нереляционные (NoSQL) базы данных»](https://github.com/netology-code/jd-homeworks/blob/master/NoSQL/README.md)

## Краткая формулировка

Необходимо реализовать Spring Boot приложение с подключением к MongoDB и поддержкой CRUD-операций для сущности пользователя:
- `id`
- `name`
- `email`
- `age`

## Ключевые требования из задания

1. Настроить проект Spring Boot с зависимостями Web + Data MongoDB.
2. Подключить MongoDB через `application.properties`.
3. Создать модель `User` с аннотациями `@Document` и `@Id`.
4. Реализовать репозиторий на базе `MongoRepository`.
5. Реализовать REST-контроллер с `GET`, `POST`, `PUT`, `DELETE`.
6. Добавить валидацию и обработку ошибок.
7. Проверить работу через HTTP-клиент (например, Postman).
