public class Main {
    // ANSI color codes for section headers
    public static final String RESET = "\033[0m";
    public static final String CYAN = "\033[0;36m";
    public static final String YELLOW = "\033[0;33m";
    public static final String RED = "\033[0;31m";

    public static void main(String[] args) {
        IFileSystem fs = new FileSystemProxy();

        User admin = new Admin("Alice");
        User editor = new Editor("Charlie");
        User viewer = new Viewer("Bob");

        System.out.println(CYAN + "==========================================================" + RESET);
        System.out.println(CYAN + "    SECURE FILE SYSTEM INITIALIZED (PROXY PATTERN)        " + RESET);
        System.out.println(CYAN + "==========================================================\n" + RESET);

        // ---------------------------------------------------------
        System.out.println(YELLOW + "[SCENARIO 1: Admin System Boot Sequence]" + RESET);
        fs.write(admin, "/etc/config.sys", "BOOT_SPEED=FAST");
        fs.write(admin, "/etc/shadow", "admin:xyz, charlie:abc");
        fs.list(admin, "/etc/");
        System.out.println();

        // ---------------------------------------------------------
        System.out.println(YELLOW + "[SCENARIO 2: Editor Daily Workflow]" + RESET);
        fs.read(editor, "/etc/config.sys");
        fs.write(editor, "/home/docs/draft.txt", "Proxy patterns act as bodyguards.");
        System.out.println();

        // ---------------------------------------------------------
        System.out.println(YELLOW + "[SCENARIO 3: Editor Boundary Testing (Unauthorized Delete)]" + RESET);
        try {
            System.out.println("-> Charlie attempts to delete the core system config...");
            fs.delete(editor, "/etc/config.sys");
        } catch (Exception e) {
            System.out.println(RED + "   [SECURITY INTERCEPT] " + e.getMessage() + RESET);
        }
        System.out.println();

        // ---------------------------------------------------------
        System.out.println(YELLOW + "[SCENARIO 4: Viewer Read-Only Access]" + RESET);
        fs.list(viewer, "/home/docs/");
        fs.read(viewer, "/home/docs/draft.txt");
        
        try {
            System.out.println("-> Bob attempts to modify the document...");
            fs.write(viewer, "/home/docs/draft.txt", "Bob was here!");
        } catch (Exception e) {
            System.out.println(RED + "   [SECURITY INTERCEPT] " + e.getMessage() + RESET);
        }

        System.out.println(CYAN + "\n==========================================================" + RESET);
        System.out.println(CYAN + "                     END OF DEMO                          " + RESET);
        System.out.println(CYAN + "==========================================================" + RESET);
    }
}