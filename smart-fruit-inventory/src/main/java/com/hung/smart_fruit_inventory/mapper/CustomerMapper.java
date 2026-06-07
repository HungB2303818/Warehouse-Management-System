package com.hung.smart_fruit_inventory.mapper;

import com.hung.smart_fruit_inventory.dto.customer.CustomerCreateRequest;
import com.hung.smart_fruit_inventory.dto.customer.CustomerResponse;
import com.hung.smart_fruit_inventory.dto.customer.CustomerUpdateRequest;
import com.hung.smart_fruit_inventory.entity.Customer;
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
