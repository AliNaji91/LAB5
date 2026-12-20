package com.example.lab5q3.Controller;


import com.example.lab5q3.API.ApiResponse;
import com.example.lab5q3.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event){
        events.add(event);
        return new ApiResponse("Event add successfully");
    }


    @GetMapping("/get")
    public ArrayList<Event> display(){
        return events;
    }


    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index , @RequestBody Event event){
        events.set(index, event);
        return new ApiResponse("Event update successfully");
    }


    @DeleteMapping("/delete/{index}")
    public ApiResponse delete(@PathVariable int index){
        events.remove(index);
        return new ApiResponse("Event delete successfully");
    }


    @PutMapping("/capacity/{index}")
    public ApiResponse changeCapacity(@PathVariable int index,@RequestBody int newcapacity){
        events.get(index).setCapacity(newcapacity);
        return new ApiResponse("Change capacity successfully");
    }

    @GetMapping("/get/{id}")
    public Event searchById(@PathVariable int id){
        for (Event event:events){
            if (event.getId()==id){
                return event;
            }
        }
        return null;
    }

}
