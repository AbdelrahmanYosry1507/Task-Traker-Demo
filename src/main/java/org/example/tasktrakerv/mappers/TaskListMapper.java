package org.example.tasktrakerv.mappers;

import org.example.tasktrakerv.domin.dto.TaskListDto;
import org.example.tasktrakerv.domin.entities.TaskList;

public interface TaskListMapper {
    TaskList toTaskList(TaskListDto taskListDto);
    TaskListDto toTaskListDto(TaskList taskList);
}
