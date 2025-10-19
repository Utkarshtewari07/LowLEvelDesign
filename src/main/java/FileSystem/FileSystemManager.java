package FileSystem;


// It will a simple singleton class to ensure we are working only on one instance of file system
public class FileSystemManager {

    private static FileSystemManager fileSystemManager;
    private String name;
    private FileSystemNode root;

    // Assumin single threaded environ for now
    public static FileSystemManager getInstance(String name){
        if(fileSystemManager == null){
            fileSystemManager = new FileSystemManager(name);
        }
        return fileSystemManager;
    }

    private FileSystemManager(String name){
        this.name= name;
        this.root = new DirectoryNode("root", "/");
    }

    public void addFileSystemNode(FileSystem.FileSystemNode fileSystemNode){
        fileSystemNode.add();
    }

    public boolean isValidFilePath(String path) {
        // Returns true because path meets all criteria
        return path != null && !path.isEmpty() && path.startsWith("/");
    }
}
