package org.example.tasktrakerv.service;

import org.example.tasktrakerv.domin.entities.Task;
import org.example.tasktrakerv.domin.entities.TaskList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskService {
    List<Task> listTasks(UUID taskListId);
    Task createTask(UUID taskListId, Task task);
    Optional<Task> getTaskById(UUID taskListId, UUID id);
    Task updateTask(UUID taskListId, UUID id, Task task);
}
