package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.dto.customer.CustomerCreateRequest;
import com.hung.warehouse_management_system.dto.customer.CustomerResponse;
import com.hung.warehouse_management_system.dto.customer.CustomerUpdateRequest;
import com.hung.warehouse_management_system.entity.Customer;
import com.hung.warehouse_management_system.enums.CommonStatus;
import com.hung.warehouse_management_system.exception.custom.DuplicateResourceException;
import com.hung.warehouse_management_system.exception.custom.ResourceNotFoundException;
import com.hung.warehouse_management_system.mapper.CustomerMapper;
import com.hung.warehouse_management_system.repository.CustomerRepository;
import com.hung.warehouse_management_system.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse create(CustomerCreateRequest request){
        if(customerRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("Email customer exists");
        }
        var customer = customerMapper.toEntity(request);
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    public List<CustomerResponse> getAll(){
        List<Customer> customers = customerRepository.findAll();
        return customerMapper.toResponseList(customers);
    }

    @Override
    public List<CustomerResponse> getByContactPerson(String contactPerson){
        List<Customer> customers = customerRepository.findByContactPerson(contactPerson);
        return customerMapper.toResponseList(customers);
    }

    @Override
    @Transactional
    public CustomerResponse update(Long id, CustomerUpdateRequest request){
        Customer customer = customerRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Customer not found")
        );

        customerMapper.update(request, customer);
        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional
    public void delete(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Customer not found")
        );
        customer.setStatus(CommonStatus.INACTIVE);
    }
}
