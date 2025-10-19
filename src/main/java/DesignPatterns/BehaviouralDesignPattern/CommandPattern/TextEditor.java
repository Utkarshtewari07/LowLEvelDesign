package DesignPatterns.BehaviouralDesignPattern.CommandPattern;

public class TextEditor {

    StringBuilder text = new StringBuilder();

    public void write(String words){
        text.append(words);
    }

    public void delete(int length){
        int start = text.length() - length;
        text.delete(start, start + length);
    }

    public String getText() {
        return text.toString();
    }
}
