import java.io.File;
import java.util.Scanner;

public class SettingsService {

    public int loadUserType() {
        try {
            Scanner s = new Scanner(new File("settings.conf"));
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.startsWith("U"))
                    return Integer.parseInt(line.substring(2));
            }
        } catch (Exception ex) {
            System.out.println("Settings not loaded");
        }
        return 1;
    }

    public PaymentType loadPaymentType() {
        try {
            Scanner s = new Scanner(new File("settings.conf"));
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.startsWith("P")) {
                    return PaymentType.valueOf(line.substring(2));
                }
            }
        } catch (Exception ex) {
            System.out.println("Settings not loaded");
        }
        return PaymentType.CASH;
    }
} 
