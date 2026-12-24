package library.controller;

import java.util.ArrayList;
import library.model.Loan;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class ShowLoansCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;

    public ShowLoansCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        ArrayList<Loan> loans = library.getCurrentLoans();
        if (loans.isEmpty()) {
            view.print("No current loans.");
        }
        for (Loan loan : loans) {
            view.showLoan(loan);
        }
    }

    public void undo() { }
    public boolean canUndo() { return false; }
}
