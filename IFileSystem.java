public interface IFileSystem {
    void read(User user, String path);
    void write(User user, String path, String content);
    void delete(User user, String path);
    void list(User user, String directory);
}