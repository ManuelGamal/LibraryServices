package library;

import java.time.LocalDate;
import java.util.Scanner;
import library.controller.LibraryController;
import library.model.LibraryFacade;
import library.view.ConsoleView;

public class Main {

    private static final String[] DEMO_INPUT = {
        "1", "S1", "Maya", "STUDENT",
        "1", "F1", "Omar", "STAFF",
        "1", "S2", "Lina", "STUDENT",
        "2", "B1", "Design Patterns", "BOOK",
        "2", "R1", "Campus Handbook", "REFERENCE",
        "3", "",
        "3", "handbook",
        "4", "S1", "B1",
        "4", "F1", "B1",
        "6", "F1", "B1",
        "7", "F1", "B1",
        "6", "F1", "B1",
        "5", "S1", "B1",
        "U",
        "8",
        "5", "S1", "B1",
        "3", "B1",
        "8",
        "9", "F1",
        "4", "S2", "B1",
        "4", "F1", "B1",
        "8",
        "5", "F1", "B1",
        "5", "F1", "B1",
        "3", "",
        "10",
        "0"
    };

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].equals("--demo");

        Scanner input;
        LocalDate today;
        if (demo) {
            input = new Scanner(String.join("\n", DEMO_INPUT));
            today = LocalDate.of(2026, 12, 10);
        } else {
            input = new Scanner(System.in);
            today = LocalDate.now();
        }

        LibraryFacade library = new LibraryFacade(today);
        ConsoleView view = new ConsoleView(input, demo);
        LibraryController controller = new LibraryController(library, view);
        controller.run();
    }
}
