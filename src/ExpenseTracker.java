
import java.util.*;

public class ExpenseTracker {
    private static ExpenseManager expenseManager;
    
    public static void main(String[] args) {
        expenseManager = new ExpenseManager();
        
        if (args.length == 0) {
            printUsage();
            return;
        }
        
        String command = args[0];
        
        try {
            switch (command) {
                case "add":
                    handleAddCommand(args);
                    break;
                case "list":
                    handleListCommand(args);
                    break;
                case "update":
                    handleUpdateCommand(args);
                    break;
                case "delete":
                    handleDeleteCommand(args);
                    break;
                case "summary":
                    handleSummaryCommand(args);
                    break;
                case "categories":
                    handleCategoriesCommand();
                    break;
                default:
                    System.out.println("Error: Unknown command '" + command + "'");
                    printUsage();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void handleAddCommand(String[] args) {
        Map<String, String> params = parseArguments(args);
        
        String description = params.get("--description");
        String amountStr = params.get("--amount");
        String category = params.get("--category");
        
        if (description == null || amountStr == null) {
            throw new IllegalArgumentException("Both --description and --amount are required");
        }
        
        try {
            double amount = Double.parseDouble(amountStr);
            int id = expenseManager.addExpense(description, amount, category);
            System.out.println("Expense added successfully (ID: " + id + ")");
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Amount must be a valid number");
        }
    }
    
    private static void handleListCommand(String[] args) {
        Map<String, String> params = parseArguments(args);
        List<Expense> expenses;
        
        String category = params.get("--category");
        String monthStr = params.get("--month");
        
        if (category != null) {
            expenses = expenseManager.getExpensesByCategory(category);
        } else if (monthStr != null) {
            try {
                int month = Integer.parseInt(monthStr);
                expenses = expenseManager.getExpensesByMonth(month);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Month must be a number between 1 and 12");
            }
        } else {
            expenses = expenseManager.getAllExpenses();
        }
        
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        
        System.out.println("# ID  Date       Description          Amount      Category");
        System.out.println("# --- ---------- -------------------- ----------  ----------");
        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }
    
    private static void handleUpdateCommand(String[] args) {
        Map<String, String> params = parseArguments(args);
        
        String idStr = params.get("--id");
        String description = params.get("--description");
        String amountStr = params.get("--amount");
        String category = params.get("--category");
        
        if (idStr == null) {
            throw new IllegalArgumentException("--id is required for update");
        }
        
        try {
            int id = Integer.parseInt(idStr);
            Double amount = amountStr != null ? Double.parseDouble(amountStr) : null;
            
            boolean success = expenseManager.updateExpense(id, description, amount, category);
            if (success) {
                System.out.println("Expense updated successfully");
            } else {
                System.out.println("Error: Expense with ID " + id + " not found");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID and Amount must be valid numbers");
        }
    }
    
    private static void handleDeleteCommand(String[] args) {
        Map<String, String> params = parseArguments(args);
        
        String idStr = params.get("--id");
        if (idStr == null) {
            throw new IllegalArgumentException("--id is required for delete");
        }
        
        try {
            int id = Integer.parseInt(idStr);
            boolean success = expenseManager.deleteExpense(id);
            if (success) {
                System.out.println("Expense deleted successfully");
            } else {
                System.out.println("Error: Expense with ID " + id + " not found");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID must be a valid number");
        }
    }
    
    private static void handleSummaryCommand(String[] args) {
        Map<String, String> params = parseArguments(args);
        
        String monthStr = params.get("--month");
        String category = params.get("--category");
        
        if (monthStr != null) {
            try {
                int month = Integer.parseInt(monthStr);
                if (month < 1 || month > 12) {
                    throw new IllegalArgumentException("Month must be between 1 and 12");
                }
                
                double total = expenseManager.getTotalExpensesForMonth(month);
                String monthName = java.time.Month.of(month).toString();
                System.out.printf("Total expenses for %s: $%.2f\n", monthName, total);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Month must be a valid number");
            }
        } else if (category != null) {
            List<Expense> categoryExpenses = expenseManager.getExpensesByCategory(category);
            double total = categoryExpenses.stream().mapToDouble(Expense::getAmount).sum();
            System.out.printf("Total expenses for category '%s': $%.2f\n", category, total);
        } else {
            double total = expenseManager.getTotalExpenses();
            System.out.printf("Total expenses: $%.2f\n", total);
        }
    }
    
    private static void handleCategoriesCommand() {
        List<String> categories = expenseManager.getCategories();
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }
        
        System.out.println("Available categories:");
        for (String category : categories) {
            double total = expenseManager.getExpensesByCategory(category)
                .stream().mapToDouble(Expense::getAmount).sum();
            System.out.printf("- %s: $%.2f\n", category, total);
        }
    }
    
    private static Map<String, String> parseArguments(String[] args) {
        Map<String, String> params = new HashMap<>();
        
        for (int i = 1; i < args.length; i += 2) {
            if (i + 1 < args.length) {
                params.put(args[i], args[i + 1]);
            } else {
                throw new IllegalArgumentException("Invalid arguments: " + Arrays.toString(args));
            }
        }
        
        return params;
    }
    
    private static void printUsage() {
        System.out.println("Expense Tracker CLI - Manage your finances");
        System.out.println("\nUsage:");
        System.out.println("  expense-tracker add --description <desc> --amount <amt> [--category <cat>]");
        System.out.println("  expense-tracker list [--category <cat>] [--month <1-12>]");
        System.out.println("  expense-tracker update --id <id> [--description <desc>] [--amount <amt>] [--category <cat>]");
        System.out.println("  expense-tracker delete --id <id>");
        System.out.println("  expense-tracker summary [--month <1-12>] [--category <cat>]");
        System.out.println("  expense-tracker categories");
        System.out.println("\nExamples:");
        System.out.println("  expense-tracker add --description \"Lunch\" --amount 20 --category \"Food\"");
        System.out.println("  expense-tracker list --month 8");
        System.out.println("  expense-tracker summary --category \"Food\"");
    }
}