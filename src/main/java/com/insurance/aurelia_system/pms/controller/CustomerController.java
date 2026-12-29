package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.CustomerResponseDto;
import com.insurance.aurelia_system.pms.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@RestController
@RequestMapping("api/pms/customers")
public class CustomerController {

    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public Page<CustomerResponseDto> getCustomers(
            @RequestParam(required = false) String customerCode,
            @RequestParam(required = false) String customerType,
            @RequestParam(required = false) String customerStatus,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(required = false) LocalDateTime updatedAtFrom,
            @RequestParam(required = false) LocalDateTime updatedAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ) {
        if(page < 0 || size < 1 || size > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameters");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("customerCode"));

        if((createdAtFrom != null && createdAtTo != null) && createdAtFrom.isAfter(createdAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Created Date Parameters");
        }
        if((updatedAtFrom != null && updatedAtTo != null) && updatedAtFrom.isAfter(updatedAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Updated Date Parameters");
        }

        return customerService.searchCustomers(
                customerCode, customerType, customerStatus,
                createdAtFrom, createdAtTo, updatedAtFrom, updatedAtTo,
                pageable
        );
    }
}
