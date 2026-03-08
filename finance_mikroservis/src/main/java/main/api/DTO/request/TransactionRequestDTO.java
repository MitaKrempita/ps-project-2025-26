package main.api.DTO.request;

import lombok.Data;

import java.time.Instant;

@Data
public class TransactionRequestDTO {
    private Integer id;
    private Integer invoiceId;
    private Integer paymentMethodId;
    private Double amount;
    private Instant transactionDate;
}
