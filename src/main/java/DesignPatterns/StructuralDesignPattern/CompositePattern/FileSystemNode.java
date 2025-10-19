package DesignPatterns.StructuralDesignPattern.CompositePattern;

import java.util.Date;

public class FileSystemNode {
    private String name;

    private Date createdAt;
    boolean isDirectory;

    FileSystemNode(String name, boolean isDirectory){
        this.createdAt= new Date();
        this.name = name;
        this.isDirectory = isDirectory;
    }

    public String getName(){
        return this.name;
    }

    public Date getCreatedAt(){
        return this.createdAt;
    }

    public void display(){
        System.out.println(this.name);
    }
}
