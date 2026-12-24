package library.controller;

import library.model.LibraryItem;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class AddItemCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;
    private String itemId;

    public AddItemCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String id = view.read("Item ID:");
        String title = view.read("Item title:");
        String type = view.read("Item type [BOOK, REFERENCE]");
        LibraryItem item = library.addItem(id, title, type);
        itemId = item.getId();
        view.showItem(item);
    }

    public void undo() {
        library.removeItem(itemId);
        view.print("Undone: item " + itemId + " removed.");
    }

    public boolean canUndo() { return true; }
}
