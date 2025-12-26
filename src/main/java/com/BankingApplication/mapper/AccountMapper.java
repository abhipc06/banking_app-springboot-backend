package com.BankingApplication.mapper;

import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto accountDto){
        Account account = new Account(

                accountDto.getAccountHolderName(),
                accountDto.getBalance(),
                accountDto.getId()
        );

        return account;
    }

    public static AccountDto maptoAccountDto(Account account){
        AccountDto accountDto = new AccountDto(
                account.getAccountHolderName(),
                account.getBalance(),
                account.getId()

        );
        return accountDto;
    }
}
