package enriquevb.tasks.services;

import enriquevb.tasks.entities.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    Task saveNewTask(Task task);

    List<Task> getAllTasks();

    void updateById(UUID id, Task task);

    void deleteById(UUID id);
}
