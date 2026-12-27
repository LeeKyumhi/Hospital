package com.sprint.mission.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/* mysql 에서 posgressql, 몽고 등등으로 바꾸기 위해서는
-- 개발자들이 직접 코드를 하나하나 바꿔야 한다.
-- springboot는 jdbc를 통해서 규칙을 만들어서 어떤 db를 사용하든지 jdbc문법에 맞춰 개발해야 한다.
-- 어떤 db를 사용하던 우리는 쉽게 바꿀 수 있습니다.
-- 우리는 코드의 변경이 거의 없어졌습니다.
-- 순수한 자바로만 동작한다. Pojo
-- 그러나 편의성은 제공하지 않았다. 그저 중간 도로를 뚤어줬을 ㅂㅂ뿐
-- 서로 가장 중요하게 생각하는 것이 다르니
-- 1번 세계는 자바 --> 객체지향 프로래밍을 추구합니다
-- 2번 세계인 db --> 안전하게 저장ㅎ하고 안전하게 값을 가져오는 것을 추구합니다/.
-- JDBC는 자바랑 <-> db연결만 해주는 친구
-- ORM 자바랑 <-> db랑 편하게 쉽게 사용할 수 있게 한 친구.
-- jdbc가 자바와 db연결해주는 통로
-- orm 자바에서 db를 쉽게 사용할 수 있도록 해주는
-- 기술 요역집인 jpa라는 인터페이스
-- 2층 hibernate는 진짜 구현하는 구현체다.
-- 과거에는 구현하는 구현체가 여러개
-- sql 문으로 전환해주는 친구가 hibernate
-- 3층 jpa data
*/

@SpringBootApplication
public class HospitalApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalApplication.class, args);
    }

}
