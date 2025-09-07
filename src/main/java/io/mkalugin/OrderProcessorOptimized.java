package io.mkalugin;

/**
 * Interface for processing order
 */
public interface OrderProcessorOptimized {
    void processOrders();
}

/**
 * Interface for sending email
 */
interface EmailService {
    void sendEmail(Order order);
}

/**
 * Interface for managing inventory
 */
interface InventoryService {
    void updateInventory(Order order);
}

/**
 * Interface for generating invoice
 */
interface InvoiceService {
    void generateInvoice(Order order);
}

/**
 * Interface for updating shipping status
 */
interface ShippingService {
    void updateShippingStatus(Order order);
}

/**
 * Interface for handling order's status
 */
interface OrderStatusHandler {
    boolean canHandle(String status);
    void handle(Order order);
}
