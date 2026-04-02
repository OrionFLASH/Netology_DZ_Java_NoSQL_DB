package ru.netology.nosql.repository;

import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import ru.netology.nosql.model.User;

/**
 * Репозиторий для доступа к данным пользователей в MongoDB.
 * Помимо стандартного CRUD предоставляет выборку по имени и возрасту.
 */
public interface UserRepository extends MongoRepository<User, String> {
    List<User> findByNameContainingIgnoreCase(String name);

    List<User> findByAge(Integer age);
}
