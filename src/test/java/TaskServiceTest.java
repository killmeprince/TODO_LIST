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

    private Task task;

    @BeforeEach
    void setUp() {
        LocalDateTime localDateTime = LocalDateTime.now().plusDays(2);
        task = new Task.TaskBuilder()
                .withName("TaskName")
                .withDescription("Desc")
                .withStatus(Status.TODO)
                .withDeadLine(localDateTime)
                .build();
    }

    @Test
    void addTask_validParams_success() {
        taskService.addTask(task);
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void addTask_invalidDeadline_throwsException() {
        task.setDeadline(LocalDateTime.now().minusDays(1));
        assertThrows(IllegalArgumentException.class,
                () -> taskService.addTask(task));
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void editTask_updatesTask() {
        when(taskRepository.findById(task.getId())).thenReturn(task);
        task.setName("UpdatedName");
        taskService.editTask(task);
        verify(taskRepository, times(1)).update(eq(task.getId()), any(Task.class));
        assertEquals("UpdatedName", task.getName());
    }

    @Test
    void deleteTask_hard_NoUserInDB() {
        doNothing().when(taskRepository).hardDelete(1);
        taskService.hardDeleteTask(1);
        verify(taskRepository, times(1)).hardDelete(1);
    }

    @Test
    void deleteTask_soft_setsDeletedTrue() {
        doAnswer(invocation -> {
            task.setDeleted(true);
            return null;
        }).when(taskRepository).softDelete(1);
        taskService.softDeleteTask(1);
        verify(taskRepository, times(1)).softDelete(1);
        assertTrue(task.isDeleted());
    }
}
