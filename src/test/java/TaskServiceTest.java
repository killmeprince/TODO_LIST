import org.example.dto.TaskDto;
import org.example.model.Status;
import org.example.model.Task;
import org.example.repository.TaskRepository;
import org.example.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;
    @InjectMocks
    private TaskService taskService;


    private TaskDto taskDto;
    private Task task;
    @BeforeEach
    void setUp() {
        LocalDateTime localDateTime = LocalDateTime.now().plusDays(2);
        taskDto = new TaskDto(1, "TaskName", "Desc", LocalDateTime.now(), localDateTime,Status.TODO);
        task = new Task.TaskBuilder()
                .withId(taskDto.getId())
                .withName(taskDto.getName())
                .withDescription(taskDto.getDescription())
                .withStatus(taskDto.getStatus())
                .withDeadLine(taskDto.getDeadline())
                .build();
    }

    @Test
    void addTask_validParams_success() {
        taskService.addTask(taskDto);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void addTask_invalidDeadline_throwsException() {
        taskDto.setDeadline(LocalDateTime.now().minusDays(1));

        assertThrows(IllegalArgumentException.class,
                () -> taskService.addTask(taskDto));

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void editTask_updatesTask() {
        when(taskRepository.findById(1)).thenReturn(task);

        taskDto.setName("UpdatedName");
        taskService.editTask(taskDto);

        verify(taskRepository).update(eq(1), any(Task.class));
        assertEquals("UpdatedName", task.getName());
    }

    @Test
    void deleteTask_setsDeletedTrue() {
        when(taskRepository.findById(1)).thenReturn(task);

        taskService.deleteTask(1);

        verify(taskRepository).update(eq(1), any(Task.class));
        assertTrue(task.isDeleted());
    }
}
