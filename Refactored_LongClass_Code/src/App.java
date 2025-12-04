public class App {
    public static void main(String[] args) {

        SettingsService settings = new SettingsService();
        DiscountService discount = new DiscountService();
        ShippingService shipping = new ShippingService();
        NotificationService notify = new NotificationService();
        LogService logs = new LogService();
        OrderRepository repo = new OrderRepository();
        OrderReport report = new OrderReport();
        OrderService orderService = new OrderService(repo, logs, report);

        int userType = settings.loadUserType();
        PaymentType payment = settings.loadPaymentType();

        Order order = new Order(
                "Ali",
                101,
                2,
                999.99,
                "Karachi",
                true,
                "Handle carefully",
                new OrderDate(12, 11, 2025)
        );

        double total = orderService.processOrder(order, userType, payment);
        double discounted = discount.apply(userType, 5000);
        int shipCost = shipping.calculate(35);

        System.out.println("Discounted total: " + discounted);
        System.out.println("Shipping cost: " + shipCost);

        logs.export();

        notify.notifyUser("Ali", "Your order has been processed successfully!");
    }
} 
