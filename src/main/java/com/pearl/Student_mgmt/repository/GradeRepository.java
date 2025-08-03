package com.pearl.Student_mgmt.repository;

import com.pearl.Student_mgmt.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GradeRepository extends JpaRepository<Grade,Integer> {
}