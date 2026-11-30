package org.msa.msa5spring.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.msa.msa5spring.entity.Employee;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> pagination(@Param("page") long page, @Param("limit") long limit);
    Employee findByPk(@Param("empId") Long id);
    // @Param("empId") Long id   id를 empId라는 이름으로 사용할거야 라는 문법
}
