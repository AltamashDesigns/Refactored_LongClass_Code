public class DiscountService {

    public double apply(int type, double amount) {
        switch (type) {
            case 1: return amount - 10;
            case 2: return amount - 2;
            case 3: return amount - 1;
            default: return amount;
        }
    }
} 
