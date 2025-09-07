package io.mkalugin;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, "confirmed"));
        orders.add(new Order(2, "shipped"));
        OrderProcessor orderProcessor = new OrderProcessor(orders);
        orderProcessor.processOrders();

        System.out.println("After optimization:");

        OrderProcessorOptimized orderProcessorOpt = createOrderProcessor(orders);
        orderProcessorOpt.processOrders();
    }

    /**
     * Factory for creating OrderProcessor
     */
    public static OrderProcessorOptimized createOrderProcessor(List<Order> orders){
        EmailService emailService = new EmailServiceImpl();
        InventoryService inventoryService = new InventoryServiceImpl();
        InvoiceService invoiceService = new InvoiceServiceImpl();
        ShippingService shippingService = new ShippingServiceImpl();

        List<OrderStatusHandler> handlers = List.of(
          new ConfirmedOrderHandler(emailService, inventoryService, invoiceService),
          new ShippedOrderHandler(shippingService)
        );

        return new OrderProcessorImplOptimized(orders, handlers);
    }
}