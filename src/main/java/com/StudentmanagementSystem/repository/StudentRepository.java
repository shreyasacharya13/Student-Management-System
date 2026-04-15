package com.StudentmanagementSystem.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.StudentmanagementSystem.entity.student;
import org.springframework.stereotype.Repository;
@Repository
public interface StudentRepository extends JpaRepository<student,Integer> {
	
}
