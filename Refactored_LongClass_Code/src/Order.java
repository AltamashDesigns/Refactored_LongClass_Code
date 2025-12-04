public class Order {
    private String userName;
    private int productId;
    private int quantity;
    private double price;
    private String address;
    private boolean urgent;
    private String notes;
    private OrderDate date;

    public Order(String userName, int productId, int quantity, double price,
                 String address, boolean urgent, String notes, OrderDate date) {
        this.userName = userName;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.address = address;
        this.urgent = urgent;
        this.notes = notes;
        this.date = date;
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int q) { this.quantity = q; }
    public double getPrice() { return price; }
    public String getUserName() { return userName; }
    public int getProductId() { return productId; }
    public OrderDate getDate() { return date; }
} 
