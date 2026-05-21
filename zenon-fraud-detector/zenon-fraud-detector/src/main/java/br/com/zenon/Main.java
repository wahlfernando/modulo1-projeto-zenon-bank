package br.com.zenon;

import br.com.zenon.fraud.FraudAnalyzer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;
import br.com.zenon.fraud.TransactionType;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        String filePath = "data/PS_20174392719_1491204439457_log.csv";

        TransactionIngestor ingestor = new TransactionIngestor();
        List<Transaction> transactions = ingestor.ingest(filePath);

        FraudAnalyzer analyzer = new FraudAnalyzer(transactions);

        System.out.println("1. Total de Fraudes: " + analyzer.countFrauds());

        System.out.println("2. Top 3 Fraudes de Maior Valor:");
        analyzer.top3FraudsByAmount()
                .forEach(amount -> System.out.printf("%.2f%n", amount));

        System.out.println("3. Clientes Suspeitos:");
        analyzer.top5SuspectClients()
                .forEach(System.out::println);

        System.out.printf("4. Prejuízo Total: %.2f%n", analyzer.totalFraudLoss());

        System.out.println("5. Fraudes por Tipo:");
        analyzer.fraudsByType()
                .forEach((type, count) -> System.out.println(" - " + type + ": " + count));
    }
}
