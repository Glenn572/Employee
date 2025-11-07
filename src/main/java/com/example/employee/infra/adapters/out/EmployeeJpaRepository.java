package com.example.employee.infra.adapters.out;

import com.example.employee.infra.adapters.out.entity.EmployeeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeJpaRepository extends JpaRepository<EmployeeJpaEntity,Long> {

    Optional<EmployeeJpaEntity> findByName(String name);

    @Query("SELECT e FROM EmployeeJpaEntity e JOIN ExamJpaEntity ex ON e.id = ex.employee.id WHERE ex.examName = :name ORDER BY ex.mark DESC LIMIT 1")
    List<EmployeeJpaEntity> findByExamName(String name);


}
