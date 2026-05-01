package br.com.zenon;

import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;
import br.com.zenon.fraud.TransactionType;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String filePath = "data/PS_20174392719_1491204439457_log.csv";

        TransactionIngestor ingestor = new TransactionIngestor();

        List<Transaction> transactions = ingestor.ingest(filePath);
        transactions.stream()
                .limit(10)
                .forEach(System.out::println);
    }
}