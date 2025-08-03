package com.pearl.Student_mgmt.controller;
import com.pearl.Student_mgmt.dto.input.GradeInput;
import com.pearl.Student_mgmt.model.Grade;
import com.pearl.Student_mgmt.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @PostMapping("/save")
    public Grade saveGrade(@RequestBody GradeInput gradeInput){
        return gradeService.saveGrade(gradeInput);
    }

    @GetMapping("/list")
    public List<Grade> getAllGrade(){
        return gradeService.getAllGrade();
    }
    @GetMapping("{id}")
    public Optional<Grade> findById(@PathVariable(value = "id") Integer id){
        return gradeService.findById(id);
    }

    @PutMapping("/update/{id}")
    public Grade updateGrade(@PathVariable Integer id,@RequestBody GradeInput gradeInput){
        return gradeService.updateGrade(id,gradeInput);
    }

    @DeleteMapping("/delete/{id}")
    public Boolean deleteGrade(@PathVariable Integer id){
        return gradeService.deleteById(id);
    }
}