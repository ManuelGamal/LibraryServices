package library.controller;

public class NoCommand implements Command {
    public void execute() { }
    public void undo() { }
    public boolean canUndo() { return false; }
}
