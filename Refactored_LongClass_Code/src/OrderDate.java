public class OrderDate {
    private int day, month, year;

    public OrderDate(int day, int month, int year) {
        this.day = day; this.month = month; this.year = year;
    }

    public String formatted() {
        return day + "/" + month + "/" + year;
    }
} 
