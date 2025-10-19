package FileSystem;

public abstract class FileSystemNode {
    private String name;
    private boolean isFile;
    private String path;

    public FileSystemNode(String name, boolean isFile, String path){
        this.name = name;
        this.isFile = isFile;
        this.path = path;
    }

    public String getName(){
        return this.name;
    }

    public abstract void add();

}
