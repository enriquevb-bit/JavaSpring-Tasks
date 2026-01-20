package enriquevb.tasks.controllers;

import enriquevb.tasks.Repositories.TaskRepository;
import enriquevb.tasks.entities.Task;
import enriquevb.tasks.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskRepository taskRepository;
    private final TaskService taskService;


    @DeleteMapping("/{id}")
    public ResponseEntity deleteById(@PathVariable("id") UUID id){
        taskService.deleteById(id);

        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity updateById(@PathVariable("id")UUID id, @RequestBody Task task){
        taskService.updateById(id, task);

        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity handlePost(@RequestBody Task task){

        taskService.saveNewTask(task);

        return new ResponseEntity(HttpStatus.CREATED);
    }

    @GetMapping
    public List<Task> listTasks(){
        return taskService.getAllTasks();
    }
}
