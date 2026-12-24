package library.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class LibraryFacade {
    private Library library = new Library();
    private MemberNotices notices = new MemberNotices();
    private AuditLog auditLog = new AuditLog();
    private LocalDate today;

    public LibraryFacade(LocalDate today) {
        this.today = today;
        library.addObserver(notices);
        library.addObserver(auditLog);
    }

    public Member registerMember(String id, String name, String category) {
        id = cleanId(id);
        name = required(name, "Name");
        category = category.trim().toUpperCase();

        BorrowingPolicy policy;
        if (category.equals("STUDENT")) {
            policy = new StudentPolicy();
        } else if (category.equals("STAFF")) {
            policy = new StaffPolicy();
        } else {
            throw new IllegalArgumentException("Choose one of [STUDENT, STAFF].");
        }

        Member member = new Member(id, name, category, policy);
        library.addMember(member);
        return member;
    }

    public LibraryItem addItem(String id, String title, String type) {
        id = cleanId(id);
        title = required(title, "Title");
        type = type.trim().toUpperCase();
        if (!type.equals("BOOK") && !type.equals("REFERENCE")) {
            throw new IllegalArgumentException("Choose one of [BOOK, REFERENCE].");
        }

        LibraryItem item = new LibraryItem(id, title, type);
        library.addItem(item);
        return item;
    }

    public ArrayList<LibraryItem> searchCatalog(String text) {
        text = text.trim().toLowerCase();
        ArrayList<LibraryItem> found = new ArrayList<>();
        for (LibraryItem item : library.getItems()) {
            if (item.getId().toLowerCase().contains(text) || item.getTitle().toLowerCase().contains(text)) {
                found.add(item);
            }
        }
        return found;
    }

    public Loan borrow(String memberId, String itemId) {
        Member member = library.findMember(cleanId(memberId));
        LibraryItem item = library.findItem(cleanId(itemId));
        boolean collectingHold = (item.getReservation() == member);

        item.borrow(member, today);

        if (collectingHold) {
            library.notifyObservers(member.getId(), "Reservation collected for " + item.getId() + ".");
        }
        Loan loan = item.getLoan();
        library.notifyObservers(member.getId(), "Borrowed " + item.getId() + ". Due " + loan.getDueDate() + ".");
        return loan;
    }

    public void returnItem(String memberId, String itemId) {
        Member member = library.findMember(cleanId(memberId));
        LibraryItem item = library.findItem(cleanId(itemId));

        item.returnItem(member);

        library.notifyObservers(member.getId(), "Returned " + item.getId() + ".");
        Member waiting = item.getReservation();
        if (waiting != null) {
            library.notifyObservers(waiting.getId(), "Hold ready for " + item.getId() + ".");
        }
    }

    public void reserve(String memberId, String itemId) {
        Member member = library.findMember(cleanId(memberId));
        LibraryItem item = library.findItem(cleanId(itemId));
        item.reserve(member);
        library.notifyObservers(member.getId(), "Reserved " + item.getId() + ".");
    }

    public void cancelReservation(String memberId, String itemId) {
        Member member = library.findMember(cleanId(memberId));
        LibraryItem item = library.findItem(cleanId(itemId));
        item.cancelReservation(member);
        library.notifyObservers(member.getId(), "Reservation canceled for " + item.getId() + ".");
    }

    public void removeMember(String id) {
        library.removeMember(cleanId(id));
    }

    public void removeItem(String id) {
        library.removeItem(cleanId(id));
    }

    public ItemSnapshot saveItem(String itemId) {
        return library.findItem(cleanId(itemId)).save();
    }

    public void undoItemChange(String action, String memberId, ItemSnapshot before) {
        Member member = library.findMember(cleanId(memberId));
        LibraryItem item = before.getItem();

        item.restore(before);

        library.notifyObservers(member.getId(), action + " of " + item.getId() + " undone.");
        Member waiting = item.getReservation();
        if (waiting != null && waiting != member) {
            library.notifyObservers(waiting.getId(), "Hold for " + item.getId() + " withdrawn. It is still on loan.");
        }
    }

    public ArrayList<Loan> getCurrentLoans() {
        ArrayList<Loan> loans = new ArrayList<>();
        for (LibraryItem item : library.getItems()) {
            if (item.getLoan() != null) {
                loans.add(item.getLoan());
            }
        }
        return loans;
    }

    public ArrayList<String> getMemberNotices(String memberId) {
        Member member = library.findMember(cleanId(memberId));
        return notices.getNotices(member.getId());
    }

    public ArrayList<String> getAuditEntries() {
        return auditLog.getEntries();
    }

    private String cleanId(String id) {
        return required(id, "ID").toUpperCase();
    }

    private String required(String text, String label) {
        if (text.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be blank.");
        }
        return text.trim();
    }
}
