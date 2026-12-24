package library.model;

import java.time.LocalDate;

public class LibraryItem {
    private String id;
    private String title;
    private String type;
    private ItemState state;
    private Loan loan;
    private Member reservation;

    public LibraryItem(String id, String title, String type) {
        this.id = id;
        this.title = title;
        this.type = type;
        state = new AvailableState(this);
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getStatus() { return state.getName(); }
    public Loan getLoan() { return loan; }
    public Member getReservation() { return reservation; }

    public void borrow(Member member, LocalDate today) { state.borrow(member, today); }
    public void returnItem(Member member) { state.returnItem(member); }
    public void reserve(Member member) { state.reserve(member); }
    public void cancelReservation(Member member) { state.cancelReservation(member); }

    ItemSnapshot save() {
        return new ItemSnapshot(this, state, loan, reservation);
    }

    void restore(ItemSnapshot before) {
        state = before.getState();
        loan = before.getLoan();
        reservation = before.getReservation();
    }

    void setState(ItemState state) { this.state = state; }
    void setReservation(Member member) { reservation = member; }
    void endLoan() { loan = null; }

    void startLoan(Member member, LocalDate today) {
        LocalDate dueDate = member.getPolicy().getDueDate(today);
        loan = new Loan(id, member, dueDate);
    }
}
