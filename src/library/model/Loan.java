package library.model;

import java.time.LocalDate;

public class Loan {
    private String itemId;
    private Member borrower;
    private LocalDate dueDate;

    public Loan(String itemId, Member borrower, LocalDate dueDate) {
        this.itemId = itemId;
        this.borrower = borrower;
        this.dueDate = dueDate;
    }

    public String getItemId() { return itemId; }
    public Member getBorrower() { return borrower; }
    public LocalDate getDueDate() { return dueDate; }
}
