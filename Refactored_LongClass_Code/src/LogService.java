import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class LogService {

    private List<String> logs = new ArrayList<>();

    public void add(String msg) {
        logs.add(msg);
    }

    public void export() {
        try (FileWriter fw = new FileWriter("logs.txt")) {
            for (String s : logs) fw.write(s + "\n");
        } catch (Exception ex) {
            System.out.println("Log export error");
        }
    }
} 
