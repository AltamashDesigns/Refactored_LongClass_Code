public class OrderReport {

    public void printReport(Order order, double total) {
        System.out.println("----- ORDER REPORT -----");
        System.out.println("User: " + order.getUserName());
        System.out.println("Product: " + order.getProductId());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Total: " + total);
        System.out.println("Date: " + order.getDate().formatted());
    }
} 
