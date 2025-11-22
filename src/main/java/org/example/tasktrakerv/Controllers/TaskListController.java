package org.example.tasktrakerv.Controllers;

import org.example.tasktrakerv.domin.dto.TaskListDto;
import org.example.tasktrakerv.domin.entities.TaskList;
import org.example.tasktrakerv.mappers.TaskListMapper;
import org.example.tasktrakerv.service.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task-lists")
public class TaskListController {
    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;


    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }
    @GetMapping
    public List<TaskListDto> getAllTaskLists() {
        return taskListService.ListTaskLists().stream()
                .map(taskListMapper::toTaskListDto)
                .toList();
    }
    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.createTaskList(taskListMapper.toTaskList(taskListDto));
        return taskListMapper.toTaskListDto(createdTaskList);
    }
    @GetMapping("/{task_list_id}")
    public TaskListDto getTaskListById(@PathVariable("task_list_id") UUID id) {
        return taskListService.getTaskListById(id).map(taskListMapper::toTaskListDto)
                .orElseThrow(() -> new RuntimeException("TaskList not found"));
    }
    @PutMapping("/{task_list_id}")
    public TaskListDto updateTaskList(@PathVariable("task_list_id") UUID id, @RequestBody TaskListDto taskListDto) {
        TaskList updatedTaskList = taskListService.updateTaskList(id, taskListMapper.toTaskList(taskListDto));
        return taskListMapper.toTaskListDto(updatedTaskList);
    }
}
