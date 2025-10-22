package BestGymEver;

import java.time.LocalDate;

public class Member {
    private String name;    // "Fredrik Berggren"
    private String personalNumber;  // "851020-6728"
    private String address;     // "Skolgränd 8..."
    private String email;   // "fredde@fakemail.se"
    private LocalDate memberSince;  // När personen blev medlem
    private LocalDate lastPaid; // Senaste betalningsdatum
    private String membershipLevel; // "Platina", "Guld", "Standard"

    public Member(String name, String address, String email, String personalNumber,
                  LocalDate memberSince,LocalDate lastPaid, String membershipLevel) {
        this.name = name;
        this.personalNumber = personalNumber;
        this.address = address;
        this.email = email;
        this.memberSince = memberSince;
        this.membershipLevel = membershipLevel;
        this.lastPaid = lastPaid;

    }

    public Member() {

    }

    //Getters
    public String getName() {
        return name;
    }
    public String getPersonalNumber() {
        return personalNumber;
    }
    public String getAddress() {
        return address;
    }
    public String getEmail() {
        return email;
    }
    public LocalDate getMemberSince() {
        return memberSince;
    }
    public LocalDate getLastPaid() {
        return lastPaid;
    }
    public String getMembershipLevel() {
        return membershipLevel;
    }
    public void setName(String name) {
        this.name = name;
    }

    //Setters
    public void setPersonalNumber(String personalNumber) {
        this.personalNumber = personalNumber;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMemberSince(LocalDate memberSince) {
        this.memberSince = memberSince;
    }
    public void setLastPaid(LocalDate lastPaid) {
        this.lastPaid = lastPaid;
    }
    public void setMembershipLevel(String membershipLevel) {
        this.membershipLevel = membershipLevel;
    }


}
