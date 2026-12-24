package library.model;

import java.time.LocalDate;

public interface BorrowingPolicy {
    LocalDate getDueDate(LocalDate borrowedOn);
}
