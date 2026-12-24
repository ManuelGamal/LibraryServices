package library.controller;

import library.model.Member;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class RegisterMemberCommand implements Command {
    private LibraryFacade library;
    private ConsoleView view;
    private String memberId;

    public RegisterMemberCommand(LibraryFacade library, ConsoleView view) {
        this.library = library;
        this.view = view;
    }

    public void execute() {
        String id = view.read("Member ID:");
        String name = view.read("Member name:");
        String category = view.read("Category [STUDENT, STAFF]");
        Member member = library.registerMember(id, name, category);
        memberId = member.getId();
        view.print("Registered " + member.getId() + " | " + member.getName() + " | " + member.getCategory());
    }

    public void undo() {
        library.removeMember(memberId);
        view.print("Undone: member " + memberId + " removed.");
    }

    public boolean canUndo() { return true; }
}
