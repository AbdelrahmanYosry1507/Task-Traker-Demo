package org.example.tasktrakerv.service.impl;

import org.example.tasktrakerv.domin.entities.Task;
import org.example.tasktrakerv.domin.entities.TaskList;
import org.example.tasktrakerv.domin.entities.TaskPriority;
import org.example.tasktrakerv.domin.entities.TaskStatus;
import org.example.tasktrakerv.repository.TaskListRepository;
import org.example.tasktrakerv.repository.TaskRepository;
import org.example.tasktrakerv.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService{
    private final TaskRepository taskRepository;
    private  final TaskListRepository taskListRepository;
    public TaskServiceImpl(TaskRepository taskRepository,TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }
    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findAllByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);
        TaskStatus taskStatus = Optional.ofNullable(task.getStatus())
                .orElse(TaskStatus.OPEN);
        TaskList taskList = this.taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("TaskList not found"));
        Task createdTask = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                LocalDateTime.now(),
                LocalDateTime.now(),
                null,
                false
        );


        return this.taskRepository.save(createdTask);
    }

    @Override
    public Optional<Task> getTaskById(UUID taskListId, UUID id) {

        return this.taskRepository.findByTaskListIdAndId(taskListId,id);
    }

    @Override
    public Task updateTask(UUID taskListId, UUID id, Task task) {
        Task existingTask = this.taskRepository.findByTaskListIdAndId(taskListId,id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());
        existingTask.setUpdatedAt(LocalDateTime.now());
        return this.taskRepository.save(existingTask);
    }
}
