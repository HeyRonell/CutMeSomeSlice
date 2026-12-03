
package com.CMSS;

import Ordering.Order;
import Ordering.OrderDescriptionFormatter;
import Ordering.OrderItem;
import Ordering.OrderStatus;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptService {

    private final OrderDescriptionFormatter formatter =
            new OrderDescriptionFormatter();

    public Path createReceipt(Order order) throws IOException {

        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        if (order.getStatus() != OrderStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Only completed orders can receive a receipt."
            );
        }

        Path directory = Path.of("receipts");
        Files.createDirectories(directory);

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String filename =
                LocalDateTime.now().format(dateFormatter) + ".txt";

        Path receiptPath = directory.resolve(filename);

        try (BufferedWriter writer = Files.newBufferedWriter(
                receiptPath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE_NEW)) {

            writer.write("CutMeSomeSlice");
            writer.newLine();
            writer.write("------------------------");
            writer.newLine();
            writer.newLine();

            for (OrderItem item : order.getItems()) {
                writer.write(formatter.formatItem(item));
                writer.newLine();
                writer.newLine();
            }

            writer.write("------------------------");
            writer.newLine();
            writer.write("Your total is: " + order.getTotal());
            writer.newLine();
            writer.write("------------------------");
            writer.newLine();
            writer.write("Thank you for your order!");
        }

        return receiptPath;
    }
}
