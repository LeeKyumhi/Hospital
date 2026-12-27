package com.sprint.mission.hospital;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Rollback
@Transactional
class DoctorRepositoryTest {
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    void 의사_저장(){
        Department department = new Department("내과");
        departmentRepository.save(department);
        Doctor doctor = new Doctor("이겸희","123123",department);
        doctorRepository.save(doctor);
    }

}