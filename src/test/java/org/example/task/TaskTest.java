package org.example.task;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    void taskShouldHaveATitle() {
        Task task = new Task("Buy milk");
        assertEquals("Buy milk",task.getTitle());
    }
}