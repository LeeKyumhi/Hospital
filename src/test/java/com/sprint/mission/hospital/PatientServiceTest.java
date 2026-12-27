package com.sprint.mission.hospital;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Transactional
@Rollback(value = false)
class PatientServiceTest {
    @Autowired
    PatientService patientService;

    @Test
    void test1(){
        Long patientId = patientService.등록(
                "김동현",
                "010-3333-4444",
                LocalDate.of(2026,10,1));
    }
    @Test
    void test2(){
       List<Patient> patientList = patientService.이름으로_찾기("수");
        System.out.println(patientList.toString());
    }

}