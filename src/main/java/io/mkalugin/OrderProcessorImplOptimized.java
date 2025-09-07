package io.mkalugin;

import java.util.List;

/**
 * Class for handling orders
 */
public class OrderProcessorImplOptimized implements OrderProcessorOptimized{
    private final List<Order> orders;
    private final List<OrderStatusHandler> statusHandlers;

    /**
     * Constructor with dependency injection
     * @param orders list of orders
     * @param statusHandlers list of statuses handlers
     */
    public OrderProcessorImplOptimized(List<Order> orders, List<OrderStatusHandler> statusHandlers) {
        this.orders = orders;
        this.statusHandlers = statusHandlers;
    }

    /**
     * Handle all orders in the list
     */
    @Override
    public void processOrders() {
        for (Order order : orders) {
            processOrder(order);
        }
    }

    /**
     * Handle order
     * @param order order for handling
     */
    public void processOrder(Order order) {
        OrderStatusHandler handler = findHandler(order.getStatus());
        if (handler != null) {
            handler.handle(order);
        } else {
            System.out.println("No handler found for status " + order.getStatus());
        }
    }

    /**
     * Find handler for status
     * @param status order's status
     * @return handler for status of null
     */
    private OrderStatusHandler findHandler(String status) {
        return statusHandlers.stream()
                .filter(handler -> handler.canHandle(status))
                .findFirst()
                .orElse(null);
    }
}
