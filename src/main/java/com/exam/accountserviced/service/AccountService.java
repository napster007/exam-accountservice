package com.exam.accountserviced.service;

import com.exam.accountserviced.dto.AccountRequest;
import com.exam.accountserviced.dto.AccountResponse;
import com.exam.accountserviced.dto.CustomerResponse;
import com.exam.accountserviced.entity.Account;
import com.exam.accountserviced.entity.Customer;
import com.exam.accountserviced.repository.AccountRepository;
import com.exam.accountserviced.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public AccountService(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public AccountResponse createAccount(AccountRequest request) {
        // generate unique customer number
        String customerNumber = String.valueOf(new Random().nextInt(90000000) + 10000000);

        Customer customer = new Customer();
        customer.setCustomerNumber(customerNumber);
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerMobile(request.getCustomerMobile());
        customer.setCustomerEmail(request.getCustomerEmail());
        customer.setAddress1(request.getAddress1());
        customer.setAddress2(request.getAddress2());

        // create account
        Account account = new Account();
        account.setAccountType(request.getAccountType().equalsIgnoreCase("S") ? "Savings" : "Checking");
        account.setAvailableBalance(500);
        account.setCustomer(customer);

        customer.setAccounts(java.util.Collections.singletonList(account));

        customerRepository.save(customer);

        return new AccountResponse(customerNumber, 201, "Customer account created");
    }

    public CustomerResponse getCustomerInfo(String customerNumber) {
        Customer customer = customerRepository.findByCustomerNumber(customerNumber)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<CustomerResponse.AccountInfo> accounts = customer.getAccounts().stream()
                .map(a -> new CustomerResponse.AccountInfo(
                        a.getAccountNumber(),
                        a.getAccountType(),
                        a.getAvailableBalance()
                ))
                .collect(Collectors.toList());

        return new CustomerResponse(
                customer.getCustomerNumber(),
                customer.getCustomerName(),
                customer.getCustomerMobile(),
                customer.getCustomerEmail(),
                customer.getAddress1(),
                customer.getAddress2(),
                accounts,
                302,
                "Customer Account found"
        );
    }
}

