package FileSystem;

public class FIleSystemMain {
    public static void main(String[] args) {

        FileSystemManager fileSystemManager = FileSystemManager.getInstance("F1");
        // Now the expectation is my filesystem manager should create some root node under which all the files and directory comes

        // Functionality: i should be able to add files and directory to filesystem
        String fName = "file1";
        String fContent = "This is the main content of file";
        String fExtension = ".txt";
        String path = "/";
        String dName = "Directory1";
        FileSystemNode file1 = new FileNode(fName,fContent,fExtension,path); // File --> we need a path where to add --> do basic validation --> add the file
        FileSystemNode directory1 = new DirectoryNode(dName,path); // Directory
        fileSystemManager.addFileSystemNode(file1);
        fileSystemManager.addFileSystemNode(directory1);
    }
}
