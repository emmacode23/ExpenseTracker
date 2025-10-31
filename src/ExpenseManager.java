
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ExpenseManager {
    private List<Expense> expenses;
    private int nextId;
    
    public ExpenseManager() {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
        loadExpenses();
    }
    
    private void loadExpenses() {
        try {
            expenses = FileHandler.loadExpenses();
            if (!expenses.isEmpty()) {
                nextId = expenses.stream().mapToInt(Expense::getId).max().getAsInt() + 1;
            }
        } catch (Exception e) {
            System.err.println("Error loading expenses: " + e.getMessage());
            expenses = new ArrayList<>();
        }
    }
    
    private void saveExpenses() {
        try {
            FileHandler.saveExpenses(expenses);
        } catch (Exception e) {
            System.err.println("Error saving expenses: " + e.getMessage());
        }
    }
    
    public int addExpense(String description, double amount, String category) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        
        Expense expense = new Expense(nextId++, description.trim(), amount, 
                                    category != null ? category.trim() : "General");
        expenses.add(expense);
        saveExpenses();
        return expense.getId();
    }
    
    public boolean updateExpense(int id, String description, Double amount, String category) {
        Expense expense = findExpenseById(id);
        if (expense == null) {
            return false;
        }
        
        if (description != null) {
            expense.setDescription(description.trim());
        }
        if (amount != null) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            expense.setAmount(amount);
        }
        if (category != null) {
            expense.setCategory(category.trim());
        }
        
        saveExpenses();
        return true;
    }
    
    public boolean deleteExpense(int id) {
        Expense expense = findExpenseById(id);
        if (expense != null) {
            expenses.remove(expense);
            saveExpenses();
            return true;
        }
        return false;
    }
    
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }
    
    public List<Expense> getExpensesByMonth(int month) {
        return expenses.stream()
            .filter(expense -> expense.getDate().getMonthValue() == month)
            .collect(Collectors.toList());
    }
    
    public List<Expense> getExpensesByCategory(String category) {
        return expenses.stream()
            .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }
    
    public double getTotalExpenses() {
        return expenses.stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }
    
    public double getTotalExpensesForMonth(int month) {
        return getExpensesByMonth(month).stream()
            .mapToDouble(Expense::getAmount)
            .sum();
    }
    
    public List<String> getCategories() {
        return expenses.stream()
            .map(Expense::getCategory)
            .distinct()
            .collect(Collectors.toList());
    }
    
    private Expense findExpenseById(int id) {
        return expenses.stream()
            .filter(expense -> expense.getId() == id)
            .findFirst()
            .orElse(null);
    }
}