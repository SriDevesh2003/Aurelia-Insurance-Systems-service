package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.CustomerResponseDto;
import com.insurance.aurelia_system.pms.entity.Customer;
import com.insurance.aurelia_system.pms.repository.CustomerRepository;
import com.insurance.aurelia_system.pms.specification.CustomerSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    private CustomerResponseDto mapToDto(Customer customer) {
        CustomerResponseDto dto = new CustomerResponseDto();
        dto.setCreatedAt(customer.getCreatedAt());
        dto.setCustomerCode(customer.getCustomerCode());
        dto.setCustomerId(customer.getCustomerId());
        dto.setCustomerStatus(customer.getCustomerStatus());
        dto.setCustomerType(customer.getCustomerType());
        dto.setUpdatedAt(customer.getUpdatedAt());

        return dto;
    }

    public Page<CustomerResponseDto> searchCustomers(
            String customerCode,
            String customerType,
            String customerStatus,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            LocalDateTime updatedAtFrom,
            LocalDateTime updatedAtTo,
            Pageable pageable
    ) {
        Specification<Customer> specification = (root,  criteriaQuery, criteriaBuilder) -> criteriaBuilder.conjunction();
        if(customerCode != null) {
            specification = specification.and(CustomerSpecification.hasCustomerCode(customerCode));
        }
        if(customerType != null) {
            specification = specification.and(CustomerSpecification.hasCustomerType(customerType));
        }
        if(customerStatus != null) {
            specification = specification.and(CustomerSpecification.hasCustomerStatus(customerStatus));
        }
        if(createdAtFrom != null) {
            specification = specification.and(CustomerSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null) {
            specification = specification.and(CustomerSpecification.hasCreatedAtTo(createdAtTo));
        }
        if(updatedAtFrom != null) {
            specification = specification.and(CustomerSpecification.hasUpdatedAtFrom(updatedAtFrom));
        }
        if(updatedAtTo != null) {
            specification = specification.and(CustomerSpecification.hasUpdatedAtTo(updatedAtTo));
        }

        return  customerRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
