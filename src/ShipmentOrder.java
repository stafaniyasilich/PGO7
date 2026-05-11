/**
 * Abstract base class for all shipment orders.
 * Implements the Template Method pattern for order processing.
 */
public abstract class ShipmentOrder implements SummaryPrintable {
    protected String orderNumber;
    protected String customerName;
    protected double distanceKm;
    protected double baseFee;
    protected boolean insured;
    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    /**
     * Template method defining the order processing workflow.
     * This method is final and cannot be overridden by subclasses.
     */
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();

        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        this.lastCalculatedPrice = price;
        printProcessingResult();
    }

    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();

    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty() || distanceKm <= 0) {
            throw new IllegalArgumentException("Basic validation failed: Check order number and distance.");
        }
    }

    /**
     * Hook method for specific validation rules in subclasses.
     */
    protected void validateSpecificRules() {
        // Default implementation does nothing
    }

    private double applyInsurance(double price) {
        return insured ? price * 1.07 : price;
    }

    /**
     * Hook method to apply business-specific discounts.
     */
    protected double applyBusinessDiscount(double price) {
        return price;
    }

    private void printProcessingResult() {
        System.out.println("Processing finished for order: " + orderNumber + ". Final price: " + lastCalculatedPrice);
    }

    @Override
    public String buildSummaryLine() {
        return String.format("Order #%s | Customer: %s | Price: %.2f",
                orderNumber, customerName, lastCalculatedPrice);
    }
}