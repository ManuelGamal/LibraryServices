package library.model;

public class ItemSnapshot {
    private LibraryItem item;
    private ItemState state;
    private Loan loan;
    private Member reservation;

    public ItemSnapshot(LibraryItem item, ItemState state, Loan loan, Member reservation) {
        this.item = item;
        this.state = state;
        this.loan = loan;
        this.reservation = reservation;
    }

    public LibraryItem getItem() { return item; }
    public ItemState getState() { return state; }
    public Loan getLoan() { return loan; }
    public Member getReservation() { return reservation; }
}
