package library.model;

import java.time.LocalDate;

public class AvailableState implements ItemState {
    private LibraryItem item;

    public AvailableState(LibraryItem item) {
        this.item = item;
    }

    public void borrow(Member member, LocalDate today) {
        item.startLoan(member, today);
        item.setState(new BorrowedState(item));
    }

    public void returnItem(Member member) {
        throw new IllegalArgumentException(item.getId() + " is not on loan.");
    }

    public void reserve(Member member) {
        throw new IllegalArgumentException("Borrow available item " + item.getId() + " directly.");
    }

    public void cancelReservation(Member member) {
        throw new IllegalArgumentException("You have no reservation for " + item.getId() + ".");
    }

    public String getName() {
        return "AVAILABLE";
    }
}
