package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record TransactionCustomer(
        String name,
        BigDecimal oldBalance,
        BigDecimal newBalance
) {
    public TransactionCustomer {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("name should not be empty");
        if (oldBalance == null)
            throw new IllegalArgumentException("oldBalance should not be null");
        if (oldBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("oldBalance should be positive: " + oldBalance);
        if (newBalance == null)
            throw new IllegalArgumentException("newBalance should not be null");
        if (newBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("newBalance should be positive: " + newBalance);
    }
}