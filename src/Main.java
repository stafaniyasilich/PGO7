/**
 * Main class to execute the shipment processing system.
 */
public class Main {
    public static void main(String[] args) {
        ShipmentOrder[] orders = new ShipmentOrder[3];

        orders[0] = new DomesticCourierShipment("DOM-01", "John", 350, 10, true, 5, false);
        orders[1] = new PickupPointShipment("PUP-02", "Alice", 50, 5, false, "M", true);
        orders[2] = new InternationalShipment("INT-03", "Bob", 1200, 50, true, "Germany", true, false);

        for (ShipmentOrder order : orders) {
            order.processOrder();
            System.out.println(order.buildSummaryLine());
            System.out.println("------------------------------------");
        }
    }
}