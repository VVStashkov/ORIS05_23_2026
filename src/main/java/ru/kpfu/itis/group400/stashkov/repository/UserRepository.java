package ru.kpfu.itis.group400.stashkov.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.kpfu.itis.group400.stashkov.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}