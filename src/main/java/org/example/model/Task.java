package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Task {
    private int id;
    private String name;
    private String description;
    private final LocalDateTime creationDate;
    private LocalDateTime deadline;
    private Status status;
    private boolean isDeleted;
    private static int counter = 0;

    public Task(String name, String description, LocalDateTime deadline, Status status) {
        this.id = ++counter;
        this.name = name;
        this.description = description;
        this.creationDate = LocalDateTime.now();
        this.deadline = deadline;
        this.status = status;
        this.isDeleted = false;
    }

    @Setter
    @Getter
    public static class TaskBuilder {
        private String name;
        private String description;
        private LocalDateTime deadline;
        private Status status;

        public TaskBuilder withName(String name) {
            setName(name);
            return this;
        }

        public TaskBuilder withDescription(String description) {
            setDescription(description);
            return this;
        }

        public TaskBuilder withDeadLine(LocalDateTime date) {
            setDeadline(date);
            return this;
        }

        public TaskBuilder withStatus(Status status) {
            setStatus(status);
            return this;
        }

        public Task build() {
            return new Task(
                    this.name,
                    this.description,
                    this.deadline,
                    this.status
            );
        }

    }
}
