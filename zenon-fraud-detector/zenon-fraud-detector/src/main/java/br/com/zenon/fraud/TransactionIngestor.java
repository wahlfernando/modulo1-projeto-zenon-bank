package br.com.zenon.fraud;

import java.io.BufferedReader;
import java.io.FileReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    public List<Transaction> ingest(String filePath) {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            int count = 0;
            br.readLine();

            while ((line = br.readLine()) != null && count < 100000) {
                try {
                    Transaction transaction = parseLine(line);
                    transactions.add(transaction);
                } catch (Exception e) {
                    String errorMessage = e instanceof NumberFormatException
                            ? "java.lang.NumberFormatException"
                            : e.getMessage();
                    System.err.println("Erro: " + line + " | " + errorMessage);
                }
                count++;
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return transactions;
    }

    private Transaction parseLine(String line) {
        String[] fields = line.split(",", -1);

        int step = Integer.parseInt(fields[0]);
        TransactionType type = TransactionType.valueOf(fields[1]);
        BigDecimal amount = new BigDecimal(fields[2]);

        TransactionCustomer origin = new TransactionCustomer(
                fields[3],
                new BigDecimal(fields[4]),
                new BigDecimal(fields[5])
        );

        TransactionCustomer recipient = new TransactionCustomer(
                fields[6],
                new BigDecimal(fields[7]),
                new BigDecimal(fields[8])
        );

        boolean isFraud = fields[9].equals("1");
        boolean isFlaggedFraud = fields[10].equals("1");

        return new Transaction(step, type, amount, origin, recipient, isFraud, isFlaggedFraud);
    }
}