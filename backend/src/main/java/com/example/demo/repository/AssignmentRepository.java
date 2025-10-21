// src/main/java/com/example/demo/repository/AssignmentRepository.java
package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}
