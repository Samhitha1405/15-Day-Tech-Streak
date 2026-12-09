package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class TaskRepositoryTest {
    @Autowired
    private TaskRepository repository;

    @Test
    void savesAndFindsTaskInDatabase() {
        Task saved = repository.save(new Task("Integration test", "TODO"));

        assertNotNull(saved.getId());
        Task found = repository.findById(saved.getId()).orElseThrow();
        assertEquals("Integration test", found.getTitle());
        assertEquals("TODO", found.getStatus());
    }
}
