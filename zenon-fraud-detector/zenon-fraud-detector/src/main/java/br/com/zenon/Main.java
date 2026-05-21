package br.com.zenon;

import br.com.zenon.fraud.FraudAnalyzer;
import br.com.zenon.fraud.Transaction;
import br.com.zenon.fraud.TransactionIngestor;
import br.com.zenon.fraud.TransactionListRepository;
import br.com.zenon.fraud.TransactionMapRepository;

import java.util.List;
import java.util.Optional;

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

                System.out.println();

                TransactionListRepository listRepo = new TransactionListRepository(transactions);

                Optional<Transaction> found = listRepo.findByOriginName("C1231006815");
                found.ifPresentOrElse(
                                System.out::println,
                                () -> System.out.println("Transação não encontrada para o cliente C1231006815"));

                Optional<Transaction> notFound = listRepo.findByOriginName("C12345");
                notFound.ifPresentOrElse(
                                System.out::println,
                                () -> System.out.println("Transação não encontrada para o cliente C12345"));

                System.out.println();

                String lastClientName = transactions.get(transactions.size() - 1).origin().name();

                long listStart = System.nanoTime();
                listRepo.findByOriginName(lastClientName);
                long listElapsed = System.nanoTime() - listStart;
                System.out.printf("Busca na List (%s): %,d ns%n", lastClientName, listElapsed);

                TransactionMapRepository mapRepo = new TransactionMapRepository(transactions);

                long mapStart = System.nanoTime();
                mapRepo.findByOriginName(lastClientName);
                long mapElapsed = System.nanoTime() - mapStart;
                System.out.printf("Busca no Map  (%s): %,d ns%n", lastClientName, mapElapsed);

        }
}
