package DesignPatterns.StructuralDesignPattern.CompositePattern;

public class FileNode extends FileSystemNode{
    private String extension;

    public FileNode(String extension, String name){
        super(name, false);
        this.extension = extension;
    }

    public String getExtension(){
        return this.extension;
    }

    @Override
    public void display(){
        System.out.println("File Name being referenced: "+ this.getName());
    }
}
