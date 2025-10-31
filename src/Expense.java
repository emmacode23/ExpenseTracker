import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {
    private int id;
    private String description;
    private double amount;
    private LocalDate date;
    private String category;
    
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    public Expense(int id, String description, double amount, String category) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = LocalDate.now();
        this.category = category;
    }
    
    public Expense(int id, String description, double amount, String date, String category) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = LocalDate.parse(date, DATE_FORMATTER);
        this.category = category;
    }
    
    public int getId() { return id; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getCategory() { return category; }
    
    public void setDescription(String description) { this.description = description; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setCategory(String category) { this.category = category; }
    
    public String toJson() {
        return String.format(
            "{\"id\":%d,\"description\":\"%s\",\"amount\":%.2f,\"date\":\"%s\",\"category\":\"%s\"}",
            id, description.replace("\"", "\\\""), amount, 
            date.format(DATE_FORMATTER), category.replace("\"", "\\\"")
        );
    }
    
    @Override
    public String toString() {
        return String.format("# %-3d %-10s %-20s $%-10.2f %s", 
            id, date.format(DATE_FORMATTER), description, amount, category);
    }
}