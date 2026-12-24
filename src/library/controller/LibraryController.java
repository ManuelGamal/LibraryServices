package library.controller;

import java.util.NoSuchElementException;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class LibraryController {
    private ConsoleView view;
    private Command[] commands = new Command[11];
    private String[] labels = new String[11];
    private Command lastCommand = new NoCommand();

    public LibraryController(LibraryFacade library, ConsoleView view) {
        this.view = view;
        setCommand(1, "Register member", new RegisterMemberCommand(library, view));
        setCommand(2, "Add catalog item", new AddItemCommand(library, view));
        setCommand(3, "Search or list catalog", new SearchCommand(library, view));
        setCommand(4, "Borrow item", new BorrowCommand(library, view));
        setCommand(5, "Return item", new ReturnCommand(library, view));
        setCommand(6, "Reserve item", new ReserveCommand(library, view));
        setCommand(7, "Cancel reservation", new CancelReservationCommand(library, view));
        setCommand(8, "List current loans", new ShowLoansCommand(library, view));
        setCommand(9, "View member notices", new ShowNoticesCommand(library, view));
        setCommand(10, "View activity log", new ShowAuditLogCommand(library, view));
    }

    public void setCommand(int number, String label, Command command) {
        commands[number] = command;
        labels[number] = label;
    }

    public void run() {
        showMenu();
        try {
            while (true) {
                String choice = view.read("Select an option (? for menu):");
                if (choice.equals("0")) {
                    break;
                }
                if (choice.equals("?")) {
                    showMenu();
                    continue;
                }
                if (choice.equalsIgnoreCase("U")) {
                    undoLast();
                    continue;
                }

                int number = -1;
                for (int i = 1; i < commands.length; i++) {
                    if (choice.equals("" + i)) {
                        number = i;
                    }
                }
                if (number == -1) {
                    view.print("Error: Unknown menu option.");
                    continue;
                }

                view.print(labels[number]);
                try {
                    commands[number].execute();
                    if (commands[number].canUndo()) {
                        lastCommand = commands[number];
                    }
                } catch (IllegalArgumentException error) {
                    view.print("Error: " + error.getMessage());
                }
            }
        } catch (NoSuchElementException endOfInput) {
            view.print("Input ended.");
        }
        view.print("Library Services closed.");
    }

    private void undoLast() {
        view.print("Undo last change");
        if (!lastCommand.canUndo()) {
            view.print("Nothing to undo.");
            return;
        }
        lastCommand.undo();
        lastCommand = new NoCommand();
    }

    private void showMenu() {
        view.print("LIBRARY SERVICES");
        for (int i = 1; i < commands.length; i++) {
            view.print(i + "  " + labels[i]);
        }
        view.print("U  Undo last change");
        view.print("0  Exit");
    }
}
