package io.github.dr3wb.sample.repository;

import io.github.dr3wb.sample.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
}
