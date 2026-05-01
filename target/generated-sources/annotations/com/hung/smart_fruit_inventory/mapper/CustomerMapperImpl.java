package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.customer.CustomerCreateRequest;
import com.hung.smart_fruit_inventory.dto.customer.CustomerResponse;
import com.hung.smart_fruit_inventory.dto.customer.CustomerUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Customer;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T09:03:01+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.2 (Oracle Corporation)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public Customer toEntity(CustomerCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Customer customer = new Customer();

        return customer;
    }

    @Override
    public CustomerResponse toResponse(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerResponse customerResponse = new CustomerResponse();

        return customerResponse;
    }

    @Override
    public void updateCustomer(CustomerUpdateRequest request, Customer customer) {
        if ( request == null ) {
            return;
        }
    }
}
