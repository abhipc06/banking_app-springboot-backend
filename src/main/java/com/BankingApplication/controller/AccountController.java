package com.BankingApplication.controller;


import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.dto.DepositMoney;
import com.BankingApplication.dto.WithdrawMoney;
import com.BankingApplication.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;


    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }


//    Add account rest api
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){

        System.out.println(accountDto);
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

//    Get single account
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){

       AccountDto accountDto =  accountService.getAccountById(id);
//       return ResponseEntity.ok(accountDto); // this is shortcut
        return new ResponseEntity<>(accountDto, HttpStatus.OK);

    }

//    Deposit
    @PutMapping("/{id}/depositAmount")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id,@RequestBody DepositMoney request){
        Double amount = request.getAmount();
        AccountDto accountDto = accountService.deposit(id,amount);
        return ResponseEntity.ok(accountDto);
    }

//    Withdraw
    @PutMapping("/{id}/withdrawAmount")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,@RequestBody WithdrawMoney request){

        Double amount = request.getAmount();
        AccountDto accountDto = accountService.withdraw(id,amount);
        return ResponseEntity.ok(accountDto);
    }

    @GetMapping
public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accountDto = accountService.getAllAccounts();

        return ResponseEntity.ok(accountDto);
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteAccountById(@PathVariable Long id){
    accountService.deleteAccount(id);

    return ResponseEntity.ok("Account Delete Successfulyy");
}
}
