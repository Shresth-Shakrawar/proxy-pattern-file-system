import java.time.LocalDateTime;

public class AuditLog {
    private static AuditLog instance;
    
    // ANSI color codes for terminal formatting
    private static final String RESET = "\033[0m";
    private static final String GREEN = "\033[0;32m";
    private static final String RED = "\033[0;31m";

    private AuditLog() {}

    public static AuditLog getInstance() {
        if (instance == null) instance = new AuditLog();
        return instance;
    }

    public void log(User user, String action, String path, String result) {
        // Color code the result status
        String resultColor = result.equals("GRANTED") ? GREEN : RED;
        
        System.out.printf("[%s] USER: %-15s | ACTION: %-6s | PATH: %-18s | RESULT: %s%s%s%n",
                LocalDateTime.now().withNano(0), 
                user.getName() + " (" + user.getClass().getSimpleName() + ")", 
                action, 
                path, 
                resultColor, 
                result, 
                RESET);
    }
}