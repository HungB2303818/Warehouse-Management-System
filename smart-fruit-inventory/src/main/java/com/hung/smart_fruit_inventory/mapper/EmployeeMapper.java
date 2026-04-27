package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.employee.EmployeeRequest;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeResponse;
import com.hung.smart_fruit_inventory.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.stereotype.Component;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EmployeeMapper {
    Employee toEntity(EmployeeRequest request);
    EmployeeResponse toResponse(Employee employee);
    void updateEmployee(EmployeeRequest request, @MappingTarget Employee employee);
}
