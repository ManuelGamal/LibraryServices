package library.controller;

import library.model.ItemSnapshot;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class ReturnCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;
    private String lastMemberId;
    private ItemSnapshot before;

    public ReturnCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String memberId = view.read("Member ID:");
        String itemId = view.read("Item ID:");
        ItemSnapshot snapshot = library.saveItem(itemId);
        library.returnItem(memberId, itemId);
        lastMemberId = memberId;
        before = snapshot;
        view.print("Return accepted.");
    }

    public void undo() {
        library.undoItemChange("Return", lastMemberId, before);
        view.print("Undone:");
        view.showItem(before.getItem());
    }

    public boolean canUndo() { return true; }
}
