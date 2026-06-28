package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.employee.EmployeeCreateRequest;
import com.hung.warehouse_management_system.dto.employee.EmployeeResponse;
import com.hung.warehouse_management_system.dto.employee.EmployeeUpdateRequest;
import com.hung.warehouse_management_system.entity.Employee;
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
