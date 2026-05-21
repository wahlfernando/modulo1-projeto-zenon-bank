package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public int countFrauds() {
        return (int) transactions.stream()
                .filter(Transaction::isFraud)
                .count();
    }

    public List<BigDecimal> top3FraudsByAmount() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();
    }

    public Set<String> top5SuspectClients() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(t -> t.origin().name())
                .distinct()
                .limit(5)
                .collect(Collectors.toSet());
    }

    public BigDecimal totalFraudLoss() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> fraudsByType() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }
}
