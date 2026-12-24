package library.controller;

import java.util.ArrayList;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class ShowNoticesCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;

    public ShowNoticesCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String memberId = view.read("Member ID:");
        ArrayList<String> notices = library.getMemberNotices(memberId);
        if (notices.isEmpty()) {
            view.print("No notices for this member.");
        }
        for (String notice : notices) {
            view.print(notice);
        }
    }

    public void undo() { }
    public boolean canUndo() { return false; }
}
