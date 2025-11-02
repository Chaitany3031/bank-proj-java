package service.impl;

import java.util.UUID;

import domain.Account;
import repository.AccountRepository;
import service.BankService;

public class BankServiceImpl implements BankService {
    private final AccountRepository accountRepository = new AccountRepository();

    @Override
    public String openAccount(String name, String email, String accountType) {
        AccountRepository accountRepository = new AccountRepository();
        // TODO Auto-generated method stub
        String customerId = UUID.randomUUID().toString();
        // String accountNumber = UUID.randomUUID().toString();
        int temp = accountRepository.findAll().size()+1;
        String accountNumber = String.format("AC%06d", temp);
        Account a = new Account(accountNumber,customerId,(double)0,accountType);
        accountRepository.save(a);
        return accountNumber;
        // throw new UnsupportedOperationException("Unimplemented method 'openAccount'");
    }

}
