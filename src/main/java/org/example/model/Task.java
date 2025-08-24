package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Task {
    private int id;
    private String name;
    private String description;
    private final LocalDateTime creationDate;
    private LocalDateTime deadline;
    private Status status;
    private boolean isDeleted;

    @Setter
    @Getter
    public static class TaskBuilder {
        private int id;
        private String name;
        private String description;
        private LocalDateTime deadline;
        private Status status;

        public TaskBuilder withId(int id) {
            setId(id);
            return this;
        }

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
            id++;
            return new Task(
                    this.id,
                    this.name,
                    this.description,
                    LocalDateTime.now(),
                    this.deadline,
                    this.status,
                    false);

        }

    }
}
