package library.model;

import java.time.LocalDate;

public interface ItemState {
    void borrow(Member member, LocalDate today);
    void returnItem(Member member);
    void reserve(Member member);
    void cancelReservation(Member member);
    String getName();
}
