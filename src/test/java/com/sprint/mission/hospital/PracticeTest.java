package com.sprint.mission.hospital;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
// 스프링 부트에 작성한 매서드 빠르게 실행하기 위한 테스트 코드이다
@SpringBootTest
@Transactional
@Rollback(value = false)
public class PracticeTest {

    //지금부터 스프링부트 안에 있는 영속 컨텍스트를 끄집어 내려한다
    @PersistenceContext
    EntityManager em;

    @Test
    void 실습_저장(){
        Department department = new Department("진짜 저장 된거 맞음?");

        // 자바에 부서를 생성 했다
        // 자바에 생성한 부서 db에 저장하려면 영속성 컨텍스트에 전달해줘야 한다.
        // 저장할 때는 persist()
        System.out.println("디비 저장 전 ");
        System.out.println(department.getId());
        em.persist(department);
        System.out.println("디비 저장 ㅎ ");
        System.out.println(department.getId());
    }
    @Test
    void 실습2_조회(){
        Department found = em.find(Department.class, 3L);
        System.out.println(found.getName());
    }
    @Test
    void 실습3_조회() {
        //영속성 컨텍스에는 업데이트라는 매서드가 없음
        // 그냥 값을 변경하면 값이 변경됨.
        Department found = em.find(Department.class, 3L);
        found.setName("양야야 이름바꿔");
    }
    @Test
    @Transactional
    void 의사_등록(){
        Department department = new Department("내과");
        em.persist(department);
        Doctor doctor = new Doctor("겸", "123123",department);
        em.persist(doctor);
        em.flush();
        em.clear();
        Doctor foundDoctor = em.find(Doctor.class, 1L);
        System.out.println(foundDoctor);
        Department foundDepartment = em.find(Department.class, 1L);
        System.out.println(foundDepartment);
    }

}
