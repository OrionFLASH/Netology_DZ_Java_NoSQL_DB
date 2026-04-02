package ru.netology.nosql.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.nosql.dto.UserRequest;
import ru.netology.nosql.dto.UserResponse;
import ru.netology.nosql.service.UserService;

/**
 * REST-контроллер для CRUD-операций с пользователями.
 * Маршруты соответствуют типовым HTTP-операциям: GET/POST/PUT/DELETE.
 */
@Validated
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable @NotBlank final String id) {
        return userService.getUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody final UserRequest request) {
        return userService.createUser(request);
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable @NotBlank final String id, @Valid @RequestBody final UserRequest request) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @NotBlank final String id) {
        userService.deleteUser(id);
    }

    @GetMapping("/search/by-name")
    public List<UserResponse> searchByName(@RequestParam @NotBlank final String name) {
        return userService.searchByName(name);
    }

    @GetMapping("/search/by-age")
    public List<UserResponse> searchByAge(@RequestParam @Min(1) final Integer age) {
        return userService.searchByAge(age);
    }
}
