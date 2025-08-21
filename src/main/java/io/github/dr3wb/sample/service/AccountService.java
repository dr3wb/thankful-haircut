package io.github.dr3wb.sample.service;

import io.github.dr3wb.sample.model.Account;
import io.github.dr3wb.sample.model.CreateAccountRequest;
import io.github.dr3wb.sample.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repo;

    public Account getAccountById(UUID accountId) {
        return repo.findById(accountId).orElseThrow();
    }

    public Account createAccount(CreateAccountRequest accountToCreate) {
        Account account = Account.builder()
                .name(accountToCreate.getName())
                .credits(accountToCreate.getCredits())
                .build();
        return repo.save(account);
    }

    @Transactional
    public void transferCredits(UUID debitAccountId, UUID creditAccountId, long creditAmount) {
        Account accountToDebit = repo.findById(debitAccountId).orElseThrow();
        Account accountToCredit = repo.findById(creditAccountId).orElseThrow();

        if (accountToDebit.getCredits() < creditAmount) {
            throw new IllegalArgumentException("Not enough credits!");
        }

        accountToDebit.setCredits(accountToDebit.getCredits() - creditAmount);
        accountToCredit.setCredits(accountToCredit.getCredits() + creditAmount);

        repo.saveAll(List.of(accountToDebit, accountToCredit));
    }
}