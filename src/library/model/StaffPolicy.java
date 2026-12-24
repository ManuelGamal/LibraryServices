package library.model;

import java.time.LocalDate;

public class StaffPolicy implements BorrowingPolicy {
    public LocalDate getDueDate(LocalDate borrowedOn) {
        return borrowedOn.plusDays(14);
    }
}
