package library.controller;

import library.model.ItemSnapshot;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class ReserveCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;
    private String lastMemberId;
    private ItemSnapshot before;

    public ReserveCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String memberId = view.read("Member ID:");
        String itemId = view.read("Item ID:");
        ItemSnapshot snapshot = library.saveItem(itemId);
        library.reserve(memberId, itemId);
        lastMemberId = memberId;
        before = snapshot;
        view.print("Reservation placed.");
    }

    public void undo() {
        library.undoItemChange("Reservation", lastMemberId, before);
        view.print("Undone:");
        view.showItem(before.getItem());
    }

    public boolean canUndo() { return true; }
}
