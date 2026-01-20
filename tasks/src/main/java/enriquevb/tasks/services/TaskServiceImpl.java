package enriquevb.tasks.services;

import enriquevb.tasks.Repositories.TaskRepository;
import enriquevb.tasks.bootstrap.BootstrapData;
import enriquevb.tasks.entities.Task;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class TaskServiceImpl implements TaskService {

    private Map<UUID, Task> taskMap;

    public TaskServiceImpl(){

        this.taskMap = new HashMap<>();

    }

    @Override
    public void deleteById(UUID id) {
        taskMap.remove(id);
    }

    @Override
    public void updateById(UUID id, Task task) {
        Task savedTask = taskMap.get(id);
        savedTask.setDescription(task.getDescription());
        savedTask.setCompleted(task.getCompleted());
    }

    @Override
    public Task saveNewTask(Task task) {
        if (task.getDescription() == null || task.getDescription().isEmpty()){
            throw new IllegalArgumentException("Añade una descripcion");
        }

        Task savedTask = Task.builder()
                .id(UUID.randomUUID())
                .version(1)
                .description(task.getDescription())
                .completed(task.getCompleted())
                .build();

        taskMap.put(savedTask.getId(), savedTask);

        return savedTask;
    }

    @Override
    public List<Task> getAllTasks(){
        return new ArrayList<>(taskMap.values());
    }
}
