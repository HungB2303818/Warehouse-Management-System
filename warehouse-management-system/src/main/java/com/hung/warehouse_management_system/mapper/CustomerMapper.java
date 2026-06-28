package com.hung.warehouse_management_system.mapper;

import com.hung.warehouse_management_system.dto.customer.CustomerCreateRequest;
import com.hung.warehouse_management_system.dto.customer.CustomerResponse;
import com.hung.warehouse_management_system.dto.customer.CustomerUpdateRequest;
import com.hung.warehouse_management_system.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CustomerMapper {
    Customer toEntity(CustomerCreateRequest request);
    CustomerResponse toResponse(Customer customer);
    List<CustomerResponse> toResponseList(List<Customer> customer);
    void update(CustomerUpdateRequest request, @MappingTarget Customer customer);
}
