package com.antonio.testetres.services;

import com.antonio.testetres.dtos.CustomerDto;
import com.antonio.testetres.dtos.CustomerResponseDto;
import com.antonio.testetres.entities.Customer;
import com.antonio.testetres.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponseDto createCustomer(CustomerDto customerDto){

        Customer customer = new Customer();
        customer.setName(customerDto.name());
        customer.setActive(true);

        Customer customerPersistido = customerRepository.save(customer);

        return new CustomerResponseDto(
                customerPersistido.getId(),
                customerPersistido.getName()
        );
    }

    public CustomerResponseDto getCustomerById(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow();

        return new CustomerResponseDto(
                customer.getId(),
                customer.getName()
        );

    }


    public Page<CustomerResponseDto> findAllCustomers(Pageable pageable){
        Page<Customer> list = customerRepository.findAll(pageable);

        List<CustomerResponseDto> dtoList = new ArrayList<>();

        for (Customer customer : list.getContent()) {
            dtoList.add(new CustomerResponseDto(customer.getId(), customer.getName()));
        }

        return new PageImpl<>(
                dtoList,
                pageable,
                list.getTotalElements()
        );
    }

    @Transactional
    public String disableCustomer(Long id){
        Customer customer = customerRepository.findById(id).orElseThrow();

        customer.setActive(false);

        return "Customer Disabled";
    }
}

