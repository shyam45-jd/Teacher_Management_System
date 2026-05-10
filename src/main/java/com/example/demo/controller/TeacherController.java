package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Teacher;
import com.example.demo.service.TeacherService;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    @Autowired
    private TeacherService service; 

    // CREATE / SAVE
    @PostMapping("/save")
    public Teacher saveTeacher(@RequestBody Teacher teacher) {
        return service.saveTeacher(teacher);
    }

    // GET ALL  
    @GetMapping("/getAll")
    public List<Teacher> getAllTeachers() {
        return service.getAllTeachers();
    }

    // GET BY ID
    @GetMapping("/getById/{id}")
    public Teacher getTeacherById(@PathVariable Long id) {
        return service.getTeacherById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public Teacher updateTeacher(
            @PathVariable Long id,
            @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        service.deleteTeacher(id);
        return "Teacher deleted successfully with id: " + id;
    }
}
