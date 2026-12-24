package library.controller;

import java.util.ArrayList;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class ShowAuditLogCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;

    public ShowAuditLogCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        ArrayList<String> entries = library.getAuditEntries();
        if (entries.isEmpty()) {
            view.print("No activity yet.");
        }
        for (String entry : entries) {
            view.print(entry);
        }
    }

    public void undo() { }
    public boolean canUndo() { return false; }
}
