package library.model;

import java.time.LocalDate;

public class StudentPolicy implements BorrowingPolicy {
    public LocalDate getDueDate(LocalDate borrowedOn) {
        return borrowedOn.plusDays(7);
    }
}
