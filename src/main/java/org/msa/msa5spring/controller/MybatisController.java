package org.msa.msa5spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.msa.msa5spring.entity.Employee;
import org.msa.msa5spring.mapper.EmployeeMapper;
import org.msa.msa5spring.request.EmployeePaginationRequestDTO;
import org.msa.msa5spring.response.GlobalResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor // final이 정의되어있는 필드의 생성자 자동생성
@RequestMapping("/api/mybatis")
public class MybatisController {
    private final EmployeeMapper employeeMapper;


    // // 세그먼트 파라미터 방식 (이런 코드는 잘안씀)
    // @GetMapping("/employees/{page}/{limit}")
    // public ResponseEntity<GlobalResponseDTO<List<Employee>>> employeesIndex(@ModelAttribute DbDTO dbDTO){
    //     List<Employee> result = employeeMapper.pagination(dbDTO.page(), dbDTO.limit());
    //     return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseDTO<>("00","정상 처리",result));
    // }

    //  쿼리 파라미터 방식
    // Valid는 @Min을 써서 달아둔것  , 유효성 검사 (DTO Validation) 노션 참고

    @GetMapping("/employees")
    public ResponseEntity<GlobalResponseDTO<List<Employee>>> employeesIndexs(@Valid EmployeePaginationRequestDTO employeePaginationRequestDTO){
        Long page = (employeePaginationRequestDTO.page()-1)* employeePaginationRequestDTO.limit();
        List<Employee> result = employeeMapper.pagination(page, employeePaginationRequestDTO.limit());
        return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseDTO<>("00","정상 처리",result));
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<GlobalResponseDTO<Employee>> show(@PathVariable Long id){
        Employee result = employeeMapper.findByPk(id);
        return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseDTO<>("00","정상 처리",result));
    }

}
