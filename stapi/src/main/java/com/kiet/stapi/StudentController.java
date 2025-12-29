package com.kiet.stapi;


import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> student=new ArrayList<>();

    @GetMapping
    public List<Student> getAll()
    {
        return student;
    }

    @PostMapping
    public Student addItem(@RequestBody Student std)
    {
        student.add(std);
        return std;
    }
}
