package org.example.tasktrakerv.mappers.Impl;

import jakarta.persistence.*;
import org.example.tasktrakerv.domin.dto.TaskListDto;
import org.example.tasktrakerv.domin.entities.Task;
import org.example.tasktrakerv.domin.entities.TaskList;
import org.example.tasktrakerv.domin.entities.TaskStatus;
import org.example.tasktrakerv.mappers.TaskListMapper;
import org.example.tasktrakerv.mappers.TaskMapper;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static java.util.stream.Collectors.toList;
@Component
public class TaskListMapperImpl implements TaskListMapper {
    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }
    @Override
    public TaskList toTaskList(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::toTask)
                                .toList())
                        .orElse(null),
                null,
                null,
                null,
                false
        );
    }

    @Override
    public TaskListDto toTaskListDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                                .map(List::size).orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::toTaskDto)
                                .toList())
                        .orElse(null)
        );
    }
    private Double calculateTaskListProgress(List<Task> tasks){
        if(tasks == null){
            return null;
        }
        long closedTasksCount = tasks.stream()
                .filter(task -> task.getStatus() == TaskStatus.CLOSED)
                .count();
        return (double) closedTasksCount / tasks.size();

    }
}
