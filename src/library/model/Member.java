package library.model;

public class Member {
    private String id;
    private String name;
    private String category;
    private BorrowingPolicy policy;

    public Member(String id, String name, String category, BorrowingPolicy policy) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.policy = policy;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BorrowingPolicy getPolicy() { return policy; }
}
