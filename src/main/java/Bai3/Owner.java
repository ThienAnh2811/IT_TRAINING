package Bai3;

public class Owner {
    private String id;
    private String fullName;
    private String email;

    public Owner(String id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("Owner[ID=%s, Name=%s, Email=%s]", id, fullName, email);
    }
}
