package ru.netology.nosql.dto;

/**
 * DTO ответа, который возвращается клиенту по REST API.
 * Позволяет не отдавать наружу внутренние детали доменной модели.
 */
public class UserResponse {
    private String id;
    private String name;
    private String email;
    private Integer age;

    public UserResponse() {
    }

    public UserResponse(final String id, final String name, final String email, final Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }
}
