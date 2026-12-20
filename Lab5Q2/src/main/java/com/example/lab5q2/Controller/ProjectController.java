package com.example.lab5q2.Controller;


import com.example.lab5q2.API.ApiResponse;
import com.example.lab5q2.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add-project")
    public ApiResponse addProject(@RequestBody Project project){
        projects.add(project);
        return new ApiResponse("Add project successfully");
    }

    @GetMapping("/display/project")
    public ArrayList<Project> displayProjects(){
        return projects;
    }


    @PutMapping("/update-project/{index}")
    public ApiResponse updateProject(@PathVariable int index,@RequestBody Project project){
        projects.set(index,project);
        return new ApiResponse("Update project successfully");
    }

    @DeleteMapping("/delete-project")
    public ApiResponse deleteProject(@PathVariable int index){
        projects.remove(index);
        return new ApiResponse("Delete project successfully");
    }


    @PutMapping("/status/{index}")
    public ApiResponse ChangeStatus(@PathVariable int index,@RequestBody boolean status){
        projects.get(index).setStatus(status);
        return new ApiResponse("Change status successfully");
    }


    @GetMapping("/get/{title}")
    public Project byTitle(@PathVariable String title){

        for (Project project : projects){
            if (project.getTitle().equalsIgnoreCase(title)){
                return project;
            }
        }
        return null;
    }


    ArrayList<Project> CompanyName = new ArrayList<>();

    @GetMapping("/display-company/{name}")
    public ArrayList<Project> byCompanyName(@PathVariable String name){

        for (Project project : projects){
            if(project.getCompanyName().equalsIgnoreCase(name)){
                CompanyName.add(project);
            }
        }
        return CompanyName;
    }

}

