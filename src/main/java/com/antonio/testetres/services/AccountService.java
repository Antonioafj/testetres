package com.antonio.testetres.services;

import com.antonio.testetres.dtos.AccountDto;
import com.antonio.testetres.dtos.AccountResponseDto;
import com.antonio.testetres.entities.Account;
import com.antonio.testetres.entities.Customer;
import com.antonio.testetres.enums.StatusAccount;
import com.antonio.testetres.repositories.AccountRepository;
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
public class AccountService {

    private final AccountRepository accountRepository;

    private final CustomerRepository customerRepository;


    public AccountResponseDto createAccount(AccountDto accountDto){
        Customer customer = customerRepository.findById(accountDto.id()).orElseThrow();

        if (!customer.isActive()){
            throw new RuntimeException("Customer is inactive");
        }

        Account account = new Account();
        account.setCustomer(customer);
        account.setStatus(StatusAccount.ACTIVE);

        Account accountPersist = accountRepository.save(account);

        return new AccountResponseDto(
                accountPersist.getId(),
                accountPersist.getCustomer().getName()
        );
    }


    public AccountResponseDto getAccountById(Long id){
        Account account = accountRepository.findById(id).orElseThrow();

        return new AccountResponseDto(
                account.getId(),
                account.getCustomer().getName()
        );
    }

    public Page<AccountResponseDto> findAccountAll(Pageable pageable){

        Page<Account> accounts = accountRepository.findAll(pageable);

        List<AccountResponseDto> accountResponseDtos = new ArrayList<>();

        for (Account account :  accounts.getContent()){

            accountResponseDtos.add(new AccountResponseDto(account.getId(), account.getCustomer().getName()));

        }
        return new PageImpl<>(
                accountResponseDtos,
                pageable,
                accounts.getTotalElements()
        );
    }

    @Transactional
    public String closeAccount(Long id){
        Account account = accountRepository.findById(id).orElseThrow();

        account.setStatus(StatusAccount.CLOSED);

        accountRepository.save(account);

        return "Account Disabled";
    }
}
