package com.pearl.Student_mgmt.service;

import com.pearl.Student_mgmt.dto.input.GradeInput;
import com.pearl.Student_mgmt.model.Grade;
import com.pearl.Student_mgmt.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    public List<Grade> getAllGrade(){
        return gradeRepository.findAll();
    }
    public Grade saveGrade(GradeInput gradeInput){
        Grade grade =new Grade();
        grade.setGrade_name(gradeInput.grade_name());
        grade.setStatus(gradeInput.status());
        return gradeRepository.save(grade);
    }

    public Grade updateGrade(Integer id, GradeInput gradeInput){
        Optional<Grade> optionalGrade = gradeRepository.findById(id);
        if(optionalGrade.isPresent()){
            Grade existingGrade = optionalGrade.get();
            existingGrade.setGrade_name(gradeInput.grade_name());
            existingGrade.setStatus(gradeInput.status());
            return gradeRepository.save(existingGrade);
        }else{
            throw new RuntimeException("Grade doesn't exist.");
        }
    }
    public Optional<Grade> findById(Integer id){
        return gradeRepository.findById(id);
    }

    public Boolean deleteById(Integer id){
        gradeRepository.deleteById(id);
        return true;
    }
}