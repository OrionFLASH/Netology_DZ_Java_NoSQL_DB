package ru.netology.nosql.service;

import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.netology.nosql.dto.UserRequest;
import ru.netology.nosql.dto.UserResponse;
import ru.netology.nosql.exception.UserNotFoundException;
import ru.netology.nosql.model.User;
import ru.netology.nosql.repository.UserRepository;

/**
 * Сервисный слой с бизнес-логикой по пользователям.
 * Здесь собраны операции создания, чтения, обновления, удаления и фильтрации.
 */
@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    public UserService(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        logger.info("Запрошен список всех пользователей");
        return userRepository.findAll().stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    public UserResponse getUserById(final String id) {
        logger.info("Запрошен пользователь по id={}", id);
        final User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        return toResponse(user);
    }

    public UserResponse createUser(final UserRequest request) {
        logger.info("Создание пользователя с email={}", request.getEmail());
        final User toSave = new User(null, request.getName(), request.getEmail(), request.getAge());
        return toResponse(userRepository.save(toSave));
    }

    public UserResponse updateUser(final String id, final UserRequest request) {
        logger.info("Обновление пользователя с id={}", id);
        final User existing = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setAge(request.getAge());
        return toResponse(userRepository.save(existing));
    }

    public void deleteUser(final String id) {
        logger.info("Удаление пользователя с id={}", id);
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    public List<UserResponse> searchByName(final String name) {
        logger.info("Поиск пользователей по имени, шаблон={}", name);
        return userRepository.findByNameContainingIgnoreCase(name).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    public List<UserResponse> searchByAge(final Integer age) {
        logger.info("Поиск пользователей по возрасту={}", age);
        return userRepository.findByAge(age).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    private UserResponse toResponse(final User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getAge());
    }
}
