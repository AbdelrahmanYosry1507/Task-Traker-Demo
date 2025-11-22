package org.example.tasktrakerv.mappers;

import org.example.tasktrakerv.domin.dto.TaskDto;
import org.example.tasktrakerv.domin.entities.Task;
import org.springframework.stereotype.Component;

@Component
public interface TaskMapper {
    Task toTask(TaskDto taskDto);
    TaskDto toTaskDto(Task task);

}
