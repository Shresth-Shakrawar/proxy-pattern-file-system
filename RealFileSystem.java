import java.util.HashMap;
import java.util.Map;

public class RealFileSystem implements IFileSystem {
    private Map<String, String> files = new HashMap<>();

    @Override
    public void read(User user, String path) {
        System.out.println(">> RealFS: Reading file content from: " + path);
    }

    @Override
    public void write(User user, String path, String content) {
        files.put(path, content);
        System.out.println(">> RealFS: Successfully wrote to: " + path);
    }

    @Override
    public void delete(User user, String path) {
        files.remove(path);
        System.out.println(">> RealFS: Successfully deleted: " + path);
    }

    @Override
    public void list(User user, String directory) {
        System.out.println(">> RealFS: Listing files in: " + directory);
    }
}