package BestGymEver;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberFileReader {

    public List<Member> loadMembers(String filepath) throws IOException {
        List<Member> members = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {

            // Hoppa över header-raden
            reader.readLine();

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");

                if (parts.length == 7) {
                    String name = parts[0].trim();
                    String address = parts[1].trim();
                    String email = parts[2].trim();
                    String personalNumber = parts[3].trim();
                    LocalDate memberSince = LocalDate.parse(parts[4].trim());
                    LocalDate lastPaid = LocalDate.parse(parts[5].trim());
                    String membershipLevel = parts[6].trim();

                    Member member = new Member();
                    member.setName(name);
                    member.setPersonalNumber(personalNumber);
                    member.setAddress(address);
                    member.setEmail(email);
                    member.setMemberSince(memberSince);
                    member.setLastPaid(lastPaid);
                    member.setMembershipLevel(membershipLevel);

                    members.add(member);
                }
            }
        }
        return members;
    }

}
