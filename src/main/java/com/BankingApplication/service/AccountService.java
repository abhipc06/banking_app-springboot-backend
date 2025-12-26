package com.BankingApplication.service;

import com.BankingApplication.dto.AccountDto;

import java.util.List;

public interface AccountService {

   abstract AccountDto  createAccount(AccountDto accountDto);
   abstract AccountDto getAccountById(Long id);
   abstract AccountDto deposit(Long id, double amount);
   abstract AccountDto withdraw(Long id,double amount);
    abstract List<AccountDto> getAllAccounts();
    abstract void deleteAccount(Long id);

}
