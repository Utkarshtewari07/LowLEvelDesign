package DesignPatterns.StructuralDesignPattern.CompositePattern;

import java.util.HashMap;
import java.util.Map;

public class DirectoryNode extends FileSystemNode{

    Map<String,FileSystemNode> files;


    public DirectoryNode(String name){
        super(name, true);
        this.files = new HashMap<>();
    }

    @Override
    public void display(){
        for(Map.Entry<String,FileSystemNode> entry : files.entrySet()){
            String name = entry.getKey();
            FileSystemNode fileSystemNode = entry.getValue();
            if(fileSystemNode.isDirectory){
                fileSystemNode.display();
            }
            else {
                System.out.println(entry.getValue());
            }

        }
    }
}
