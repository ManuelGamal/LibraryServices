package library.controller;

import java.util.ArrayList;
import library.model.LibraryItem;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class SearchCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;

    public SearchCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String text = view.read("ID or title (blank lists all):");
        ArrayList<LibraryItem> items = library.searchCatalog(text);
        if (items.isEmpty()) {
            view.print("No matching items.");
        }
        for (LibraryItem item : items) {
            view.showItem(item);
        }
    }

    public void undo() { }
    public boolean canUndo() { return false; }
}
