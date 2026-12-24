package library.controller;

import library.model.Loan;
import library.model.ItemSnapshot;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class BorrowCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;
    private String lastMemberId;
    private ItemSnapshot before;

    public BorrowCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String memberId = view.read("Member ID:");
        String itemId = view.read("Item ID:");
        ItemSnapshot snapshot = library.saveItem(itemId);
        Loan loan = library.borrow(memberId, itemId);
        lastMemberId = memberId;
        before = snapshot;
        view.showLoan(loan);
    }

    public void undo() {
        library.undoItemChange("Borrow", lastMemberId, before);
        view.print("Undone:");
        view.showItem(before.getItem());
    }

    public boolean canUndo() { return true; }
}
