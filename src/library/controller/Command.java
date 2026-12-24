package library.controller;

public interface Command {
    void execute();
    void undo();
    boolean canUndo();
}
