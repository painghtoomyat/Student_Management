package com.pearl.Student_mgmt.controller;

import com.pearl.Student_mgmt.dto.input.StudentInput;
import com.pearl.Student_mgmt.model.Student;
import com.pearl.Student_mgmt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("{id}")
    public Optional<Student> getStudentById(@PathVariable(value="id") Integer id){
        return studentService.findById(id);
    }

    @PostMapping("/save")
    public Student saveStudent(@RequestBody StudentInput studentInput){
        return studentService.saveStudent(studentInput);
    }
    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable(value="id") Integer studentId,@RequestBody StudentInput studentInput){
        return studentService.update(studentId,studentInput);
    }

    @DeleteMapping("/delete/{id}")
    public Boolean deleteStudent(@PathVariable Integer id){
        return studentService.deleteById(id);
    }
}