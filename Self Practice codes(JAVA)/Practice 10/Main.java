public class Main {
    public static void main(String[] args) {
        // 1. Create a DeliveryDesk instance
        DeliveryDesk desk = new DeliveryDesk("Main Campus Desk");

        // 2. Create Customers
// Pass 3 String parameters: ID, Name, Address
	Customer customer1 = new Customer("C-101", "Ali", "Lahore");
	Customer customer2 = new Customer("C-102", "Sara", "Islamabad");
        // 3. Create FoodOrders (orderId, customer, billNumber, totalAmount)
        FoodOrder order1 = new FoodOrder("ORD-001", customer1, "BILL-1001", 1250.0);
        FoodOrder order2 = new FoodOrder("ORD-002", customer2, "BILL-1002", 850.5);
        FoodOrder order3 = new FoodOrder("ORD-003", customer1, "BILL-1003", 450.0);
        FoodOrder order4 = new FoodOrder("ORD-004", customer2, "BILL-1004", 600.0); // Extra order to test array capacity limit

        // 4. Create DeliveryRiders
        DeliveryRider rider1 = new DeliveryRider("R-201", "Usman", "Bike");
        DeliveryRider rider2 = new DeliveryRider("R-202", "Bilal", "Motorcycle");
        DeliveryRider rider3 = new DeliveryRider("R-203", "Hamza", "Bike"); // Extra rider to test array capacity limit

        // 5. Add Orders to DeliveryDesk
        System.out.println("=== Adding Orders ===");
        desk.addOrder(order1);
        desk.addOrder(order2);
        desk.addOrder(order3);
        desk.addOrder(order4); // Should print "Full" because max orders is 3

        System.out.println();

        // 6. Add Riders to DeliveryDesk
        System.out.println("=== Adding Riders ===");
        desk.addRider(rider1);
        desk.addRider(rider2);
        desk.addRider(rider3); // Should print "Busy" because max riders is 2

        System.out.println();

        // 7. Display Order Details
        System.out.println("=== Order 1 Details ===");
        order1.displayOrder();

        System.out.println("=== Order 2 Details ===");
        order2.displayOrder();
    }
}