package br.com.zenon.fraud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactionsByOrigin;

    public TransactionMapRepository(List<Transaction> transactions) {
        transactionsByOrigin = new HashMap<>();
        for (Transaction t : transactions) {
            transactionsByOrigin.put(t.origin().name(), t);
        }
    }

    @Override
    public Optional<Transaction> findByOriginName(String name) {
        return Optional.ofNullable(transactionsByOrigin.get(name));
    }
}
