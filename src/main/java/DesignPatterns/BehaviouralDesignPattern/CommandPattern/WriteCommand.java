package DesignPatterns.BehaviouralDesignPattern.CommandPattern;

public class WriteCommand implements Command{

    private TextEditor textEditor;
    private String words;

    public WriteCommand(TextEditor textEditor, String words){
        this.textEditor = textEditor;
        this.words = words;
    }

    @Override
    public void execute() {
        System.out.println("Executing write command...");
        textEditor.write(words);
    }

    @Override
    public void undo(){
        textEditor.delete(words.length());
    }
}
