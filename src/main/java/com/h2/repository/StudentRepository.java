package com.h2.repository;

import com.h2.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;


public interface StudentRepository extends JpaRepository<Student, Long> {
    @Transactional
    default Student updateOrInsert(Student entity) {
        return save(entity);
    }

}
