package org.example.tasktrakerv.Controllers;

import org.example.tasktrakerv.domin.dto.TaskDto;
import org.example.tasktrakerv.domin.entities.Task;
import org.example.tasktrakerv.mappers.TaskMapper;
import org.example.tasktrakerv.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task-lists/{task_list_id}/tasks")
public class TaskController {
    private final TaskService taskService;
    private final TaskMapper taskMapper;
    public TaskController(TaskService taskService,TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }
    @GetMapping
    public List<TaskDto> listTasks(@PathVariable("task_list_id") UUID taskListId) {
        return taskService.listTasks(taskListId)
                .stream()
                .map(taskMapper::toTaskDto)
                .toList();
    }
    @PostMapping
    public TaskDto createTask(@PathVariable("task_list_id") UUID taskListId, @RequestBody TaskDto taskDto) {
        Task createdTask = taskService.createTask(taskListId, taskMapper.toTask(taskDto));
        return taskMapper.toTaskDto(createdTask);
    }
    @GetMapping("/{task_id}")
    public TaskDto getTaskById(@PathVariable("task_list_id") UUID taskListId, @PathVariable("task_id") UUID id) {
        return taskService.getTaskById(taskListId, id)
                .map(taskMapper::toTaskDto)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
    }
    @PutMapping("/{task_id}")
    public TaskDto updateTask(@PathVariable("task_list_id") UUID taskListId, @PathVariable("task_id") UUID id, @RequestBody TaskDto taskDto) {
        Task updatedTask = taskService.updateTask(taskListId, id, taskMapper.toTask(taskDto));
        return taskMapper.toTaskDto(updatedTask);
    }
}
