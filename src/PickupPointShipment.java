/**
 * Specific implementation for shipments delivered to a pickup point.
 */
public class PickupPointShipment extends ShipmentOrder {
    private String lockerSize;
    private boolean fragile;

    public PickupPointShipment(String orderNumber, String customerName, double distanceKm,
                               double baseFee, boolean insured,
                               String lockerSize, boolean fragile) {
        super(orderNumber, customerName, distanceKm, baseFee, insured);
        this.lockerSize = lockerSize;
        this.fragile = fragile;
    }

    @Override
    protected double calculateBasePrice() {
        return baseFee + (distanceKm * 0.75);
    }

    @Override
    protected double calculateAdditionalFee() {
        double fee = 0;
        switch (lockerSize) {
            case "S": fee += 5.00; break;
            case "M": fee += 10.00; break;
            case "L": fee += 18.00; break;
        }
        if (fragile) {
            fee += 12.00;
        }
        return fee;
    }

    @Override
    protected void validateSpecificRules() {
        if (lockerSize == null || !(lockerSize.equals("S") || lockerSize.equals("M") || lockerSize.equals("L"))) {
            throw new IllegalArgumentException("Invalid locker size: " + lockerSize);
        }
    }
}