package library.model;

import java.util.ArrayList;

public class Library {
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private ArrayList<LibraryObserver> observers = new ArrayList<>();

    public void addObserver(LibraryObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String memberId, String message) {
        for (LibraryObserver observer : observers) {
            observer.update(memberId, message);
        }
    }

    public void addMember(Member member) {
        for (Member m : members) {
            if (m.getId().equals(member.getId())) {
                throw new IllegalArgumentException("Member ID " + member.getId() + " already exists.");
            }
        }
        members.add(member);
    }

    public void addItem(LibraryItem item) {
        for (LibraryItem i : items) {
            if (i.getId().equals(item.getId())) {
                throw new IllegalArgumentException("Item ID " + item.getId() + " already exists.");
            }
        }
        items.add(item);
    }

    public void removeMember(String id) {
        members.remove(findMember(id));
    }

    public void removeItem(String id) {
        items.remove(findItem(id));
    }

    public Member findMember(String id) {
        for (Member m : members) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        throw new IllegalArgumentException("Unknown member " + id + ".");
    }

    public LibraryItem findItem(String id) {
        for (LibraryItem i : items) {
            if (i.getId().equals(id)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Unknown item " + id + ".");
    }

    public ArrayList<LibraryItem> getItems() {
        return items;
    }
}
