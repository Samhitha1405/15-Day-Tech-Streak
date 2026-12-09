package com.example.taskmanager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void allReturnsTasksFromRepository() {
        List<Task> tasks = List.of(new Task(1L, "Study", "TODO"));
        when(repository.findAll()).thenReturn(tasks);

        List<Task> result = service.all();

        assertEquals(1, result.size());
        assertEquals("Study", result.get(0).getTitle());
        verify(repository).findAll();
    }

    @Test
    void createSavesTaskExactlyOnce() {
        Task input = new Task("Build API", "TODO");
        Task saved = new Task(10L, "Build API", "TODO");
        when(repository.save(input)).thenReturn(saved);

        Task result = service.create(input);

        assertEquals(10L, result.getId());
        verify(repository, times(1)).save(input);
    }

    @Test
    void getByIdReturnsExistingTask() {
        Task task = new Task(3L, "Write tests", "IN_PROGRESS");
        when(repository.findById(3L)).thenReturn(Optional.of(task));

        Task result = service.getById(3L);

        assertEquals("Write tests", result.getTitle());
        verify(repository).findById(3L);
    }

    @Test
    void getByIdThrowsWhenTaskDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.getById(99L));
        verify(repository).findById(99L);
    }

    @Test
    void deleteRemovesExistingTask() {
        when(repository.existsById(5L)).thenReturn(true);

        service.delete(5L);

        verify(repository).existsById(5L);
        verify(repository).deleteById(5L);
    }

    @Test
    void deleteThrowsWhenTaskDoesNotExist() {
        when(repository.existsById(404L)).thenReturn(false);

        assertThrows(TaskNotFoundException.class, () -> service.delete(404L));
        verify(repository, never()).deleteById(anyLong());
    }
}
