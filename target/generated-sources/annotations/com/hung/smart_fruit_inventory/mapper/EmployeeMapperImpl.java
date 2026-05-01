package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.employee.EmployeeRequest;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeResponse;
import com.hung.smart_fruit_inventory.entity.Employee;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T09:03:01+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public Employee toEntity(EmployeeRequest request) {
        if ( request == null ) {
            return null;
        }

        Employee employee = new Employee();

        return employee;
    }

    @Override
    public EmployeeResponse toResponse(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeResponse employeeResponse = new EmployeeResponse();

        return employeeResponse;
    }

    @Override
    public void updateEmployee(EmployeeRequest request, Employee employee) {
        if ( request == null ) {
            return;
        }
    }
}
