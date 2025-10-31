import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "expenses.json";
    
    public static void saveExpenses(List<Expense> expenses) throws IOException {
        StringBuilder jsonBuilder = new StringBuilder();
        jsonBuilder.append("[\n");
        
        for (int i = 0; i < expenses.size(); i++) {
            jsonBuilder.append("  ").append(expenses.get(i).toJson());
            if (i < expenses.size() - 1) {
                jsonBuilder.append(",");
            }
            jsonBuilder.append("\n");
        }
        jsonBuilder.append("]");
        
        Files.write(Paths.get(FILE_NAME), jsonBuilder.toString().getBytes());
    }
    
    public static List<Expense> loadExpenses() throws IOException {
        List<Expense> expenses = new ArrayList<>();
        
        if (!Files.exists(Paths.get(FILE_NAME))) {
            return expenses;
        }
        
        String content = new String(Files.readAllBytes(Paths.get(FILE_NAME)));
        content = content.trim();
        
        if (content.isEmpty() || content.equals("[]")) {
            return expenses;
        }
        
        String jsonContent = content.substring(1, content.length() - 1).trim();
        String[] expenseStrings = jsonContent.split("},\\s*\\{");
        
        for (String expenseStr : expenseStrings) {
            try {
                expenseStr = expenseStr.trim();
                if (expenseStr.startsWith("{")) {
                    expenseStr = expenseStr.substring(1);
                }
                if (expenseStr.endsWith("}")) {
                    expenseStr = expenseStr.substring(0, expenseStr.length() - 1);
                }
                
                Expense expense = parseExpenseJson("{" + expenseStr + "}");
                if (expense != null) {
                    expenses.add(expense);
                }
            } catch (Exception e) {
                System.err.println("Warning: Skipping malformed expense data: " + e.getMessage());
            }
        }
        
        return expenses;
    }
    
    private static Expense parseExpenseJson(String json) {
        try {
            int id = extractIntValue(json, "id");
            String description = extractStringValue(json, "description");
            double amount = extractDoubleValue(json, "amount");
            String date = extractStringValue(json, "date");
            String category = extractStringValue(json, "category");
            
            return new Expense(id, description, amount, date, category);
        } catch (Exception e) {
            return null;
        }
    }
    
    private static int extractIntValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) return -1;
        
        int valueStart = keyIndex + searchKey.length();
        int valueEnd = json.indexOf(",", valueStart);
        if (valueEnd == -1) valueEnd = json.indexOf("}", valueStart);
        
        String valueStr = json.substring(valueStart, valueEnd).trim();
        return Integer.parseInt(valueStr);
    }
    
    private static double extractDoubleValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) return -1;
        
        int valueStart = keyIndex + searchKey.length();
        int valueEnd = json.indexOf(",", valueStart);
        if (valueEnd == -1) valueEnd = json.indexOf("}", valueStart);
        
        String valueStr = json.substring(valueStart, valueEnd).trim();
        return Double.parseDouble(valueStr);
    }
    
    private static String extractStringValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int keyIndex = json.indexOf(searchKey);
        if (keyIndex == -1) return "";
        
        int valueStart = json.indexOf("\"", keyIndex + searchKey.length()) + 1;
        int valueEnd = json.indexOf("\"", valueStart);
        
        return json.substring(valueStart, valueEnd);
    }
}