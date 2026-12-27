package com.sprint.mission.hospital;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Long 등록(String name, String phone, LocalDate birthDate) {
        if (patientRepository.existsByPhone(phone)) {
            throw new IllegalArgumentException("이미 등록된 전화번호입니다");
        }
        Patient saved = patientRepository.save(new Patient(name, phone, birthDate));
        return saved.getId();
    }

    @Transactional
    public List<Patient> 이름으로_찾기(String keyword) {
        return patientRepository.findByNameContaining(keyword);
    }

    @Transactional
    public void 전화번호_변경(Long id, String phone) {
        Patient p = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("없는 환자"));
        p.changePhone(phone);          // 변경 감지가 UPDATE를 만든다
    }
}
