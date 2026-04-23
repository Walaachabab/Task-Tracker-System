package com.udemycourse.springboot.task_tracker_system.Controller;
import java.util.ArrayList;
import com.udemycourse.springboot.task_tracker_system.Model.Task;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.ArrayList;

// endpoints
@RestController
@RequestMapping("/tasks")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<Task>();


// 1 endpoint : Read(GET)
    @GetMapping("/get")
public ArrayList<Task> getTasks() {
        return tasks;
    }

// 2 endpoint: Creat(POST)
    @PostMapping("/add")
   public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "Task added successfully";
    }

// 3 endpoint: Update(PUT)
@PutMapping("/update/{index}")
public String updateTask(@PathVariable int index, @RequestBody Task task) {
    tasks.set(index, task);
    return "Task updated successfully";
}

// 4 endpoint: Delete (Delete)
    @DeleteMapping("/delete/{index}")
    public String deleteTask(@PathVariable int index) {
        tasks.remove(index);
        return "Task deleted successfully";
    }

// 5 endpoint : Change the task status as done or not done
    @PutMapping("/change-status/{index}")
    public String changeStatus(@PathVariable int index) {
        if (tasks.get(index).getStatus().equals("not done")) {
            tasks.get(index).setStatus("done");
        } else {
            tasks.get(index).setStatus("not done");
        }
        return "Task status changed successfully";
    }


    // 6 endpoint : Search
    @GetMapping("/search/{title}")
    public Task searchTask(@PathVariable String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                return t;
            }
        }
        return null;
    }


}
