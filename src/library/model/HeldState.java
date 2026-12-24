package library.model;

import java.time.LocalDate;

public class HeldState implements ItemState {
    private LibraryItem item;

    public HeldState(LibraryItem item) {
        this.item = item;
    }

    public void borrow(Member member, LocalDate today) {
        if (member != item.getReservation()) {
            throw new IllegalArgumentException(item.getId() + " is held for another member.");
        }
        item.setReservation(null);
        item.startLoan(member, today);
        item.setState(new BorrowedState(item));
    }

    public void returnItem(Member member) {
        throw new IllegalArgumentException(item.getId() + " is not on loan.");
    }

    public void reserve(Member member) {
        throw new IllegalArgumentException(item.getId() + " already has a reservation.");
    }

    public void cancelReservation(Member member) {
        if (member != item.getReservation()) {
            throw new IllegalArgumentException("You have no reservation for " + item.getId() + ".");
        }
        item.setReservation(null);
        item.setState(new AvailableState(item));
    }

    public String getName() {
        return "HELD";
    }
}
