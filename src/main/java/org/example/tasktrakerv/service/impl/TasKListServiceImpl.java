package org.example.tasktrakerv.service.impl;

import org.example.tasktrakerv.domin.entities.TaskList;
import org.example.tasktrakerv.repository.TaskListRepository;
import org.example.tasktrakerv.service.TaskListService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TasKListServiceImpl implements TaskListService {
    private final TaskListRepository taskListRepository;

    public TasKListServiceImpl(TaskListRepository taskListRepository) {
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<TaskList> ListTaskLists() {
        return taskListRepository.findAll();
    }

    LocalDateTime now = LocalDateTime.now();
    @Override
    public TaskList createTaskList(TaskList taskList) {
        if (taskList.getId() != null) {
            throw new IllegalArgumentException("TaskList already has an id");
        }
        if(taskList.getTitle() == null && taskList.getTitle().isBlank()){
            throw new IllegalArgumentException("TaskList title is required");
        }
        return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now,
                null,
                false
        ));
    }

    @Override
    public Optional<TaskList> getTaskListById(UUID id) {
        return taskListRepository.findById(id);
    }

    @Override
    public TaskList updateTaskList(UUID id, TaskList taskList) {

        TaskList existingTaskList = taskListRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TaskList not found"));
        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setUpdatedAt(now);
        return taskListRepository.save(existingTaskList);
    }
}
