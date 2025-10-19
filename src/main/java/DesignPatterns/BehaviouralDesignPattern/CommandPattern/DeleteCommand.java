package DesignPatterns.BehaviouralDesignPattern.CommandPattern;

public class DeleteCommand implements Command{
    private TextEditor textEditor;
    private String words;

    public DeleteCommand(TextEditor textEditor, String words){
        this.textEditor = textEditor;
        this.words = words;
    }


    @Override
    public void execute() {

    }

    @Override
    public void undo() {

    }
}
