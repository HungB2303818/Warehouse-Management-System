package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.employee.EmployeeCreateRequest;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeResponse;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EmployeeMapper {
    Employee toEntity(EmployeeCreateRequest request);
    EmployeeResponse toResponse(Employee employee);
    List<EmployeeResponse> toResponseList(List<Employee> employee);
    void updateEmployee(EmployeeUpdateRequest request, @MappingTarget Employee employee);
}
