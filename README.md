# Netology DZ: NoSQL (MongoDB + Spring Boot)

Учебный проект для домашнего задания Нетологии по теме нереляционных баз данных.  
Реализовано REST-приложение на Spring Boot с CRUD-операциями для коллекции пользователей в MongoDB.

## Постановка задачи и ТЗ

Исходная формулировка задания размещена в `Docs/NoSQL-task.md`.  
Оригинал задания: [README NoSQL в репозитории Netology](https://github.com/netology-code/jd-homeworks/blob/master/NoSQL/README.md).

Цель реализации:
- создать Spring Boot приложение;
- подключить MongoDB;
- реализовать CRUD для `User`;
- добавить валидацию и обработку ошибок;
- покрыть основные API-сценарии тестами.

## Структура проекта

- `src/main/java/ru/netology/nosql` — основной код приложения;
- `src/main/resources` — конфигурация (`application.properties`, `logback-spring.xml`);
- `src/test/java/ru/netology/nosql` — автотесты контроллера;
- `Docs` — исходные материалы и формулировка задания;
- `.env.example` — пример переменных окружения;
- `README.md` — основная документация проекта.

## Подробности решения

Реализация построена по слоям:
- **model**: `User` — MongoDB-документ коллекции `users`;
- **repository**: `UserRepository` — стандартный CRUD + выборки по имени и возрасту;
- **service**: `UserService` — бизнес-операции и преобразование моделей в DTO;
- **controller**: `UserController` — REST API;
- **dto**: `UserRequest`, `UserResponse` — входные/выходные модели API;
- **exception**: `GlobalExceptionHandler`, `UserNotFoundException` — единый формат ошибок.

## Переменные окружения

- `MONGODB_URI` — строка подключения к MongoDB (по умолчанию `mongodb://localhost:27017/netology_nosql_db`);
- `SERVER_PORT` — порт запуска HTTP-сервера (по умолчанию `8080`).

Пример заполнения: `.env.example`.

## Список функций и методов

### Основные методы контроллера

- `UserController.getAllUsers()` — получить всех пользователей (`GET /api/users`);
- `UserController.getById(String id)` — получить пользователя по id (`GET /api/users/{id}`);
- `UserController.create(UserRequest request)` — создать пользователя (`POST /api/users`);
- `UserController.update(String id, UserRequest request)` — обновить пользователя (`PUT /api/users/{id}`);
- `UserController.delete(String id)` — удалить пользователя (`DELETE /api/users/{id}`);
- `UserController.searchByName(String name)` — поиск по имени (`GET /api/users/search/by-name?name=...`);
- `UserController.searchByAge(Integer age)` — поиск по возрасту (`GET /api/users/search/by-age?age=...`).

### Основные методы сервиса

- `UserService.getAllUsers()` — чтение всех пользователей;
- `UserService.getUserById(String id)` — чтение пользователя по id;
- `UserService.createUser(UserRequest request)` — создание новой записи;
- `UserService.updateUser(String id, UserRequest request)` — изменение существующей записи;
- `UserService.deleteUser(String id)` — удаление записи;
- `UserService.searchByName(String name)` — фильтрация по имени;
- `UserService.searchByAge(Integer age)` — фильтрация по возрасту.

## Примеры использования API

### Создание пользователя

`POST /api/users`

```json
{
  "name": "Иван Петров",
  "email": "ivan.petrov@example.com",
  "age": 29
}
```

### Обновление пользователя

`PUT /api/users/{id}`

```json
{
  "name": "Иван Петров",
  "email": "ivan.petrov+new@example.com",
  "age": 30
}
```

## Логирование

Логи пишутся в каталог `log`:
- `INFO_application_YYYYMMDD_HH.log` — ключевые рабочие события;
- `DEBUG_application_YYYYMMDD_HH.log` — диагностические сообщения.

Формат строки DEBUG:

`дата время - [уровень] - сообщение [class: <имя класса> | def: <имя функции>]`

## Установка и запуск

1. Убедиться, что установлены:
   - JDK 17+;
   - Maven 3.9+;
   - MongoDB (локально или удалённо).
2. Скопировать `.env.example` в `.env` и при необходимости изменить значения.
3. Запустить MongoDB.
4. Выполнить:

```bash
mvn clean test
mvn spring-boot:run
```

5. Проверить API:
   - `http://localhost:8080/api/users`
   - `http://localhost:8080/api/users/search/by-name?name=иван`
   - `http://localhost:8080/api/users/search/by-age?age=29`

## Сценарии тестирования и ожидаемое поведение

- Создание пользователя с корректными данными возвращает `201 Created` и JSON созданной сущности.
- Создание с невалидным `email`/`age` возвращает `400 Bad Request`.
- Запрос несуществующего `id` возвращает `404 Not Found`.
- Удаление существующего пользователя возвращает `204 No Content`.
- Поиск по имени и возрасту возвращает отфильтрованные списки.

## Проверка соответствия заданию

- Проект создан на Spring Boot и использует MongoDB через Spring Data.
- Реализована сущность `User` с полями `id`, `name`, `email`, `age`.
- Настроен репозиторий на базе `MongoRepository<User, String>`.
- Доступны CRUD-операции через REST-контроллер:
  - `GET /api/users`
  - `GET /api/users/{id}`
  - `POST /api/users`
  - `PUT /api/users/{id}`
  - `DELETE /api/users/{id}`
- Добавлены дополнительные методы поиска:
  - `GET /api/users/search/by-name`
  - `GET /api/users/search/by-age`
- Валидация входных данных включена через аннотации `jakarta.validation`.
- Обработка ошибок реализована централизованно через `@RestControllerAdvice`.
- Код снабжён комментариями на русском языке в ключевых классах.

## Результаты проверки

Проверка сборки и тестов:

```bash
mvn clean test
```

Ожидаемый результат: успешная сборка и прохождение тестов контроллера (`UserControllerTest`).

## История версий

### v1.0.0

- Инициализирован Spring Boot проект для MongoDB CRUD.
- Добавлены модель, репозиторий, сервис, контроллер, DTO и обработчик ошибок.
- Настроены валидация и логирование INFO/DEBUG в отдельные файлы.
- Добавлены базовые тесты контроллера и документация (`README.md`, `Docs/NoSQL-task.md`).
- Актуализирована документация: добавлены разделы соответствия требованиям и результатов проверки.
