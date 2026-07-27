package model;

/**
 * Represents a library member.
 */
public class Member {

    private String memberId;
    private String name;
    private String phone;
    private String email;

    public Member(String memberId, String name, String phone, String email) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // ---------- Getters ----------
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    // ---------- Setters ----------
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Pipe-delimited representation used for saving to / loading from members.txt
     */
    @Override
    public String toString() {
        return memberId + "|" + name + "|" + phone + "|" + email;
    }

    /**
     * Recreates a Member from a pipe-delimited line stored in members.txt
     */
    public static Member fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        return new Member(parts[0], parts[1], parts[2], parts[3]);
    }

    public void displayMember() {
        System.out.printf("%-8s %-20s %-15s %-25s%n", memberId, name, phone, email);
    }
}
