package io.mkalugin;

/**
 * Service for sending email
 */
public class EmailServiceImpl implements EmailService {

    @Override
    public void sendEmail(Order order) {
        System.out.println("Sending email for order #" + order.getId());
    }
}

/**
 * Service for managing inventory
 */
class InventoryServiceImpl implements InventoryService {

    @Override
    public void updateInventory(Order order) {
        System.out.println("Updating inventory for order #" + order.getId());
    }
}

/**
 * Service for generating invoice
 */
class InvoiceServiceImpl implements InvoiceService {
    @Override
    public void generateInvoice(Order order) {
        System.out.println("Generating invoice for order #" + order.getId());
    }
}

/**
 * Service for updating shipping status
 */
class ShippingServiceImpl implements ShippingService {
    @Override
    public void updateShippingStatus(Order order) {
        System.out.println("Updating shipping status for order #" + order.getId());
    }
}