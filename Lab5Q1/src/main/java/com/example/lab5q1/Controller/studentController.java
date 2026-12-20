package com.example.lab5q1.Controller;


import com.example.lab5q1.API.ApiResponse;
import com.example.lab5q1.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/student")
public class studentController {

    ArrayList<Student> students = new ArrayList<>();

    @PostMapping("/add-student")
    public ApiResponse addStudent(@RequestBody Student student){
        students.add(student);
        return new ApiResponse("Student add successfully");
    }

    @GetMapping("/display-student")
    public ArrayList<Student> displayStudent(){
        return students;
    }


    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index ,@RequestBody Student student){
        students.set(index,student);
        return new ApiResponse("Student update successfully");
    }



    @DeleteMapping("/delete-student/{index}")
    public ApiResponse delete(@PathVariable int index){
        students.remove(index);
        return new ApiResponse("Student delete successfully");
    }



    @GetMapping("/honors")
    public ArrayList<String> honorsCategories(){
        ArrayList<String> honors = new ArrayList<>();
        for (Student student:students){
            if (student.getGPA()>=4.75){
                honors.add(student.getName()+" : First class honors");
            }else if (student.getGPA()>=4.25){
                honors.add(student.getName()+" : Second class honors");
            }else {
                honors.add(student.getName()+" : Without honors");
            }
        }
        return honors;
    }


    ArrayList<Student> greater = new ArrayList<>();

    @GetMapping("/display-grater")
    public ArrayList<Student> displayGreater(){
        double sum = 0;
        for (Student student: students){
            sum += student.getGPA();
        }
        double avr = sum/students.size();

        for (Student student: students){
            if (student.getGPA()>avr){
                greater.add(student);
            }
        }
        return greater;
    }





}
