package com.example.tasktracker.Controller;

import com.example.tasktracker.ApiResponse.ApiResponse;
import com.example.tasktracker.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {
ArrayList<Task> tasks= new ArrayList<>();
   @GetMapping("/get")
   public ArrayList<Task> getTask(){
       return tasks;
   }
   @PostMapping("/add")
   public  String addTask(@RequestBody Task task){
       tasks.add(task);
       return "task added successfully";
   }
   @PutMapping("/update/{index}")
   public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task){
       tasks.set(index, task);
       return new ApiResponse("task update successfully");
   }
   @DeleteMapping("/delete/{index}")
   public ApiResponse deleteTask(@PathVariable int index){
       tasks.remove(index);
       return new ApiResponse("delete successfully");
   }
   @PutMapping("/status/{index}")
   public ApiResponse changeStatus(@PathVariable int index){
       Task task = tasks.get(index);
       if(task.getStatus().equalsIgnoreCase("done")){
           task.setStatus("not done");
       } else {
           task.setStatus("done");
       }
       return new ApiResponse("Task update it successfully");
   }
   @GetMapping("/search/{title}")
   public ApiResponse searchTitle(@PathVariable String title){
       for(Task task:tasks){
           if(task.getTitle().equalsIgnoreCase(title)){
               return new ApiResponse("Task found " +tasks);
           }
       }
       return new ApiResponse("Task not found");
   }
}
