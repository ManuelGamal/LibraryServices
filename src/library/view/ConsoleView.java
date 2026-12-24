package library.view;

import java.util.Scanner;
import library.model.LibraryItem;
import library.model.Loan;

public class ConsoleView {
    private Scanner input;
    private boolean echo;

    public ConsoleView(Scanner input, boolean echo) {
        this.input = input;
        this.echo = echo;
    }

    public String read(String prompt) {
        System.out.println(prompt);
        String answer = input.nextLine().trim();
        if (echo) {
            System.out.println("> " + answer);
        }
        return answer;
    }

    public void print(String line) {
        System.out.println(line);
    }

    public void showItem(LibraryItem item) {
        print(item.getId() + " | " + item.getTitle() + " | " + item.getType() + " | " + item.getStatus());
    }

    public void showLoan(Loan loan) {
        print(loan.getItemId() + " | " + loan.getBorrower().getId() + " (" + loan.getBorrower().getCategory()
                + ") | Due " + loan.getDueDate());
    }
}
