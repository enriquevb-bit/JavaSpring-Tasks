package enriquevb.tasks.bootstrap;

import enriquevb.tasks.Repositories.TaskRepository;
import enriquevb.tasks.entities.Task;
import enriquevb.tasks.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BootstrapData implements CommandLineRunner {

    private final TaskRepository taskRepository;
    private final TaskService taskService;

    @Override
    public void run(String... args) throws Exception {
        Task task1 = Task.builder()
                .description("Test task")
                .completed(false)
                .build();
        taskRepository.save(task1);
        taskService.saveNewTask(task1);
    }
}
