package library.model;

import java.util.ArrayList;
import java.util.HashMap;

public class MemberNotices implements LibraryObserver {
    private HashMap<String, ArrayList<String>> inboxes = new HashMap<>();

    public void update(String memberId, String message) {
        if (!inboxes.containsKey(memberId)) {
            inboxes.put(memberId, new ArrayList<>());
        }
        inboxes.get(memberId).add(message);
    }

    public ArrayList<String> getNotices(String memberId) {
        if (!inboxes.containsKey(memberId)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(inboxes.get(memberId));
    }
}
