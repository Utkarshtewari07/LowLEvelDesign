package FileSystem;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DirectoryNode extends FileSystemNode {
    Map<String, FileSystemNode> files = new HashMap<>();

    public DirectoryNode(String name, String path ){
        super(name, false, path);
    }

    public void add(FileSystemNode fileSystemNode){
        files.put(fileSystemNode.getName(), fileSystemNode);
    }

    public void update(FileSystemNode fileSystemNode){
        files.replace(fileSystemNode.getName(), fileSystemNode);
    }

    public void delete(FileSystemNode fileSystemNode){
        files.remove(fileSystemNode.getName());
    }
}
