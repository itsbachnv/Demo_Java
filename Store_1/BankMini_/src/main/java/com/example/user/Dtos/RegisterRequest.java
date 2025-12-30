package com.example.user.Dtos;

import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class RegisterRequest {
    @NotNull
    private UUID userId;

    @PositiveOrZero
    private BigDecimal initialBalance = BigDecimal.ZERO;
}
