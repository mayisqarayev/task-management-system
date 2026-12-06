package com.task.taskmanagement.exception.task;

public class TaskAlreadyDeletedException  extends RuntimeException {
    public TaskAlreadyDeletedException(String message) {
        super(message);
    }
}
