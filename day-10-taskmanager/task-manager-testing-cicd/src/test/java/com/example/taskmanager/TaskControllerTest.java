package com.example.taskmanager;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockBean
    private TaskService service;

    @Test
    void getAllReturnsOkAndTaskJson() throws Exception {
        when(service.all()).thenReturn(List.of(new Task(1L, "Study", "TODO")));

        mvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Study"))
                .andExpect(jsonPath("$[0].status").value("TODO"));
        verify(service).all();
    }

    @Test
    void createReturnsCreatedAndSavedTask() throws Exception {
        when(service.create(any(Task.class))).thenReturn(new Task(7L, "Read docs", "TODO"));

        mvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Read docs\",\"status\":\"TODO\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.title").value("Read docs"));
        verify(service).create(any(Task.class));
    }

    @Test
    void getByIdReturnsTask() throws Exception {
        when(service.getById(2L)).thenReturn(new Task(2L, "Practice", "IN_PROGRESS"));

        mvc.perform(get("/api/tasks/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Practice"));
        verify(service).getById(2L);
    }

    @Test
    void deleteReturnsNoContent() throws Exception {
        doNothing().when(service).delete(4L);

        mvc.perform(delete("/api/tasks/4"))
                .andExpect(status().isNoContent());
        verify(service).delete(4L);
    }
}
