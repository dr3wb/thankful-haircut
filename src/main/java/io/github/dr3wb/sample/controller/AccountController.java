package io.github.dr3wb.sample.controller;

import io.github.dr3wb.sample.model.CreateAccountRequest;
import io.github.dr3wb.sample.model.TransferCreditRequest;
import io.github.dr3wb.sample.model.Account;
import io.github.dr3wb.sample.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest account) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAccount(account));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<Account> getAccountById(@PathVariable(name = "accountId") UUID accountId) {
        return ResponseEntity.ok(service.getAccountById(accountId));
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@RequestBody TransferCreditRequest transferCreditRequest) {
        service.transferCredits(transferCreditRequest.getAccountIdToDebit(), transferCreditRequest.getAccountIdToCredit(), transferCreditRequest.getCreditAmount());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
