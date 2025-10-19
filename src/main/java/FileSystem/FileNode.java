package FileSystem;

import java.io.File;

public class FileNode extends FileSystemNode {
    private String content;
    private String extension;

    public FileNode(String name, String content, String extension, String path){
        super(name, true, path);
        this.content=content;
        this.extension = extension;

    }

    public String getContent(){
        return this.content;
    }

    public String getExtension(){
        return this.extension;
    }

    @Override
    public void add(){

    }

}
