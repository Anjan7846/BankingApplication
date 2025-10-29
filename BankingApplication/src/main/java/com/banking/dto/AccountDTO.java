package com.example.banking.dto;


import lombok.*;


import javax.validation.constraints.*;
import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDTO {


    private Long id;


    @NotBlank(message = "ownerName is required")
    private String ownerName;


    @NotBlank(message = "accountType is required")
    private String accountType;


    @NotNull(message = "balance is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "balance must be >= 0")
    private BigDecimal balance;
}