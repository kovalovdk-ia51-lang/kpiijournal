package com.example.journal.repository;

import com.example.journal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Цей метод автоматично згенерує SQL-запит для пошуку користувача за логіном
    User findByLogin(String login);
}