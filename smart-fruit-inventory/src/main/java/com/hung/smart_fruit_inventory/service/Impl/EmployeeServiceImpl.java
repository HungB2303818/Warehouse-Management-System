package com.hung.smart_fruit_inventory.service.Impl;

import com.hung.smart_fruit_inventory.dto.employee.EmployeeCreateRequest;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeResponse;
import com.hung.smart_fruit_inventory.dto.employee.EmployeeUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Employee;
import com.hung.smart_fruit_inventory.mapper.EmployeeMapper;
import com.hung.smart_fruit_inventory.repository.EmployeeRepository;
import com.hung.smart_fruit_inventory.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeMapper mapper;
    private final EmployeeRepository repository;

    @Override
    public EmployeeResponse create(EmployeeCreateRequest request){
        Employee employee = mapper.toEntity(request);
        repository.save(employee);
        return mapper.toResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAll(){
        List<Employee> list = repository.findAll();
        return mapper.toResponseList(list);
    }

    @Override
    public EmployeeResponse getById(Long id){
        Employee employee = repository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found!"));
        return mapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeUpdateRequest request){
        Employee employee = repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found!"));
        mapper.updateEmployee(request, employee);
        employee = repository.save(employee);
        return mapper.toResponse(employee);
    }

    @Override
    public void delete(Long id){
        if(!repository.existsById(id))
            throw new RuntimeException("Employee not found!");
        repository.deleteById(id);

    }
}
