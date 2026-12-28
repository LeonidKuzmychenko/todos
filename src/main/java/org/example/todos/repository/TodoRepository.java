package org.example.todos.repository;

import org.example.todos.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    Optional<Todo> findByTitleIgnoreCase(String title);
    void deleteAllByDoneIsTrue();
}