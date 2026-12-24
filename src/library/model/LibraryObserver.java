package library.model;

public interface LibraryObserver {
    void update(String memberId, String message);
}
