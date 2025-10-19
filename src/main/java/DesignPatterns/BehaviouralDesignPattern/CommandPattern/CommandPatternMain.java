package DesignPatterns.BehaviouralDesignPattern.CommandPattern;

public class CommandPatternMain {
    // Implementing a simple Text editor with write undo and save functionality
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        Command command1  = new WriteCommand(textEditor, "Guess My Name...");
        Command command2  = new WriteCommand(textEditor, "Utkarsh ");
        CommandManager commandManager = new CommandManager();
        commandManager.executeCommand(command1);
        commandManager.executeCommand(command2);
        commandManager.undo();
//        textEditor.
    }
}
