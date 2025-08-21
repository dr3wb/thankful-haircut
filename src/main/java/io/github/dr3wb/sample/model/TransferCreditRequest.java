package io.github.dr3wb.sample.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class TransferCreditRequest {
    private UUID accountIdToDebit;
    private UUID accountIdToCredit;
    private long creditAmount;
}
