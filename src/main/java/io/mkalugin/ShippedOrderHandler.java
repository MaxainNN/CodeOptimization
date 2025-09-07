package io.mkalugin;

/**
 * Handler for status "shipped"
 */
public class ShippedOrderHandler implements OrderStatusHandler{

    private final ShippingService shippingService;

    public ShippedOrderHandler(ShippingService shippingService) {
        this.shippingService = shippingService;
    }
    @Override
    public boolean canHandle(String status) {
        return "shipped".equals(status);
    }

    @Override
    public void handle(Order order) {
        shippingService.updateShippingStatus(order);
    }
}
