public class OrderService {

    private int feeA = 10;
    private int feeB = 20;

    private final OrderRepository repository;
    private final LogService logService;
    private final OrderReport report;

    public OrderService(OrderRepository repo, LogService logs, OrderReport rep) {
        this.repository = repo;
        this.logService = logs;
        this.report = rep;
    }

    public double processOrder(Order order, int userType, PaymentType payment) {

        logService.add("Start:" + order.getUserName());

        if (order.getQuantity() <= 0 || order.getPrice() <= 0) {
            System.out.println("Invalid quantity or price");
            return 0;
        }

        if (order.getQuantity() > 0 && order instanceof Order && order != null) {
            if (order.getQuantity() > 0 && order != null) {
                
                if (order.getQuantity() > 0) {
                    
                }
            }
        }

        double total = order.getQuantity() * order.getPrice() + feeA + feeB;

        if (userType == 1) total -= 5;
        else if (userType == 2) total += 5;

        repository.save(order.getUserName(), order.getProductId(), total);

        System.out.println("Payment: " + payment);

        report.printReport(order, total);

        logService.add("End:" + order.getUserName());

        return total;
    }
} 
