public class FileSystemProxy implements IFileSystem {
    private RealFileSystem realFileSystem;
    private AuditLog logger;

    public FileSystemProxy() {
        this.realFileSystem = new RealFileSystem();
        this.logger = AuditLog.getInstance();
    }

    private void check(User user, Permission p, String action, String path) {
        if (user.getPermissions().contains(p)) {
            logger.log(user, action, path, "GRANTED");
        } else {
            logger.log(user, action, path, "DENIED");
            throw new RuntimeException("ACCESS DENIED: " + user.getName() + " lacks " + p + " rights.");
        }
    }

    @Override
    public void read(User u, String p) { check(u, Permission.READ, "READ", p); realFileSystem.read(u, p); }
    
    @Override
    public void write(User u, String p, String c) { check(u, Permission.WRITE, "WRITE", p); realFileSystem.write(u, p, c); }
    
    @Override
    public void delete(User u, String p) { check(u, Permission.DELETE, "DELETE", p); realFileSystem.delete(u, p); }
    
    @Override
    public void list(User u, String d) { check(u, Permission.LIST, "LIST", d); realFileSystem.list(u, d); }
}