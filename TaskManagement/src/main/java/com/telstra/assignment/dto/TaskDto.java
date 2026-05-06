package com.telstra.assignment.dto;

import com.telstra.assignment.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TaskDto {
	
	@NotBlank(message = "Title must not be blank")
    private String title;

    @NotNull(message = "Status is required")
    private TaskStatus status;

    public String getTitle() { return title; }
    public TaskStatus getStatus() { return status; }

    public void setTitle(String title) { this.title = title; }
    public void setStatus(TaskStatus status) { this.status = status; }


}
