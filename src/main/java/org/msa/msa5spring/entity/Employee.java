package org.msa.msa5spring.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class Employee {
    // 데이터 타입을 객체 타입으로 만들어야함
    // DTO 작성
    private Long empId;
    private String name;
    private LocalDate birth;
    private Character gender;
    private LocalDate hireAt;
    private LocalDate fireAt;
    private Long sup_id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;



}
