
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class PaymentFileIngestion {


    static class PaymentException extends Exception {
        PaymentException(String message, Throwable cause) {
            super(message, cause);
        }
    }


    static class ValidationException extends PaymentException {
        ValidationException(String message, Throwable cause) {
            super(message, cause);
        }
    }


    static class ReconciliationException extends PaymentException {
        ReconciliationException(String message) {
            super(message, null);
        }
    }


    static class InvalidAmountException extends ValidationException {
        InvalidAmountException(String message) {
            super(message, null);
        }
    }


    static class AuditWriter implements AutoCloseable {

        public void write(String message) {
            System.out.println("AUDIT: " + message);
        }

        public void close() {
            System.out.println("Audit Writer Closed");
        }
    }


    static class Payment {
        String id;
        double amount;
        String mode;

        Payment(String id, double amount, String mode) {
            this.id = id;
            this.amount = amount;
            this.mode = mode;
        }
    }

    public static void main(String[] args) {

        List<Payment> payments = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try (
                BufferedReader br = new BufferedReader(
                        new FileReader("payments.csv")
                );
                AuditWriter audit = new AuditWriter()
        ) {

            String line;


            br.readLine();

            while ((line = br.readLine()) != null) {

                try {

                    String[] data = line.split(",");

                    if (data.length != 3) {
                        throw new ValidationException(
                                "Invalid CSV format", null
                        );
                    }

                    String id = data[0].trim();
                    double amount;

                    try {
                        amount = Double.parseDouble(data[1].trim());
                    } catch (NumberFormatException e) {
                        throw new ValidationException(
                                "Invalid number: " + id, e
                        );
                    }


                    if (amount <= 0) {
                        throw new InvalidAmountException(
                                "Invalid amount: " + id
                        );
                    }


                    if (amount > 50000) {
                        throw new ReconciliationException(
                                "Payment requires reconciliation: " + id
                        );
                    }

                    String mode = data[2].trim();


                    payments.add(new Payment(id, amount, mode));

                    audit.write("Payment processed: " + id);

                } catch (InvalidAmountException e) {

                    errors.add("InvalidAmountException");
                    System.out.println(e.getMessage());

                } catch (ValidationException e) {

                    errors.add("ValidationException");
                    System.out.println(e.getMessage());
                    System.out.println("Original cause: " + e.getCause());

                } catch (ReconciliationException e) {

                    errors.add("ReconciliationException");
                    System.out.println(e.getMessage());

                } catch (PaymentException e) {

                    errors.add("PaymentException");
                    System.out.println(e.getMessage());
                }
            }

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }

        // Group error counts
        Map<String, Long> errorSummary = errors.stream()
                .collect(Collectors.groupingBy(
                        e -> e,
                        Collectors.counting()
                ));


        Map<String, Double> totalAmount = payments.stream()
                .collect(Collectors.groupingBy(
                        p -> p.mode,
                        Collectors.summingDouble(p -> p.amount)
                ));


        System.out.println("\nError Summary:");

        errorSummary.forEach((key, value) ->
                System.out.println(key + " = " + value)
        );


        System.out.println("\nTotal Amount Per Mode:");

        totalAmount.forEach((key, value) ->
                System.out.println(key + " = " + value)
        );


        try (
                PrintWriter writer = new PrintWriter("error_report.txt")
        ) {

            writer.println("ERROR SUMMARY");

            errorSummary.forEach((key, value) ->
                    writer.println(key + " = " + value)
            );

            writer.println("\nPAYMENT MODE TOTAL");

            totalAmount.forEach((key, value) ->
                    writer.println(key + " = " + value)
            );

        } catch (IOException e) {

            System.out.println("Report Error: " + e.getMessage());
        }
    }
}
