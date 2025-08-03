package com.pearl.Student_mgmt.service;

import com.pearl.Student_mgmt.dto.input.StudentInput;
import com.pearl.Student_mgmt.model.Grade;
import com.pearl.Student_mgmt.model.Student;
import com.pearl.Student_mgmt.repository.GradeRepository;
import com.pearl.Student_mgmt.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private GradeRepository gradeRepository;
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Optional<Student> findById(Integer id){
        return studentRepository.findById(id);
    }

    public Student saveStudent(StudentInput studentInput){
        Student student = new Student();
        Optional<Grade> grade = gradeRepository.findById(studentInput.grade_id());
        student.setStudent_name(studentInput.student_name());
        student.setGender(studentInput.gender());
        student.setEmail(studentInput.email());
        student.setAddress(studentInput.address());
        student.setGrade(grade.get());
        Student createdStudent = studentRepository.save(student);
        return createdStudent;
    }
    public Student update(Integer id,StudentInput newStu){
        Optional<Student> student = studentRepository.findById(id);
        if(student.isPresent()){
            Optional<Grade> grade = gradeRepository.findById(newStu.grade_id());
            Student existStudent = student.get();
            existStudent.setStudent_name(newStu.student_name());
            existStudent.setGender(newStu.gender());
            existStudent.setEmail(newStu.email());
            existStudent.setAddress(newStu.address());
            existStudent.setGrade(grade.get());
            return studentRepository.save(existStudent);
        }else {
            throw new RuntimeException("Student Not Found");
        }
    }
    public Boolean deleteById(Integer id){
        studentRepository.deleteById(id);
        return true;
    }
}