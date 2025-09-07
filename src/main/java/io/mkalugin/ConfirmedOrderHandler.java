package io.mkalugin;

/**
 * Handler for status "confirmed"
 */
public class ConfirmedOrderHandler implements OrderStatusHandler{
    private final EmailService emailService;
    private final InventoryService inventoryService;
    private final InvoiceService invoiceService;

    public ConfirmedOrderHandler(EmailService emailService,
                                 InventoryService inventoryService,
                                 InvoiceService invoiceService) {
        this.emailService = emailService;
        this.inventoryService = inventoryService;
        this.invoiceService = invoiceService;
    }

    @Override
    public boolean canHandle(String status) {
        return "confirmed".equals(status);
    }

    @Override
    public void handle(Order order) {
        emailService.sendEmail(order);
        inventoryService.updateInventory(order);
        invoiceService.generateInvoice(order);
    }
}
