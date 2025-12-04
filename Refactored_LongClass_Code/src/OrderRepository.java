import java.io.FileWriter;

public class OrderRepository {

    public void save(String userName, int productId, double total) {
        try (FileWriter fw = new FileWriter("order_data.txt", true)) {
            fw.write("U:" + userName + " P:" + productId + " T:" + total + "\n");
        } catch (Exception ex) {
            System.out.println("Write error");
        }
    }
} 
