package ru.netology.nosql.exception;

/**
 * Исключение бизнес-уровня для ситуации, когда пользователь не найден по id.
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(final String id) {
        super("Пользователь с id '" + id + "' не найден");
    }
}
