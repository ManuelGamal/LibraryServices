package library.model;

import java.util.ArrayList;

public class AuditLog implements LibraryObserver {
    private ArrayList<String> entries = new ArrayList<>();

    public void update(String memberId, String message) {
        entries.add(memberId + " | " + message);
    }

    public ArrayList<String> getEntries() {
        return new ArrayList<>(entries);
    }
}
