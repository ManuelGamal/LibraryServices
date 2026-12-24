package library.model;

import java.time.LocalDate;

public class BorrowedState implements ItemState {
    private LibraryItem item;

    public BorrowedState(LibraryItem item) {
        this.item = item;
    }

    public void borrow(Member member, LocalDate today) {
        throw new IllegalArgumentException(item.getId() + " is already on loan.");
    }

    public void returnItem(Member member) {
        if (member != item.getLoan().getBorrower()) {
            throw new IllegalArgumentException("Only the current borrower may return " + item.getId() + ".");
        }
        item.endLoan();
        if (item.getReservation() == null) {
            item.setState(new AvailableState(item));
        } else {
            item.setState(new HeldState(item));
        }
    }

    public void reserve(Member member) {
        if (member == item.getLoan().getBorrower()) {
            throw new IllegalArgumentException("You already have " + item.getId() + " on loan.");
        }
        if (item.getReservation() != null) {
            throw new IllegalArgumentException(item.getId() + " already has a reservation.");
        }
        item.setReservation(member);
    }

    public void cancelReservation(Member member) {
        if (member != item.getReservation()) {
            throw new IllegalArgumentException("You have no reservation for " + item.getId() + ".");
        }
        item.setReservation(null);
    }

    public String getName() {
        return "BORROWED";
    }
}
