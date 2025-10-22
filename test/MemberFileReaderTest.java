import BestGymEver.Member;
import BestGymEver.MemberFileReader;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemberFileReaderTest {

    @Test
    void readValidMemberFile() throws IOException {

        Path tempFile = Files.createTempFile("gym_medlemmar", ".txt");
        String fileContent = "Namn;Adress;Mailadress;Personnummer;Datum_köpt_gymmedlemskap;Datum_senast_uppdaterad;Medlemsnivå\n" +
                "Fredrik Berggren;Skolgränd 8, 16819 Norrköping;fredde@fakemail.se;851020-6728;2019-12-30;2021-12-30;Platina\n";

        Files.writeString(tempFile,fileContent);
        MemberFileReader reader = new MemberFileReader();

        List<Member> members = reader.loadMembers(tempFile.toString());

        assertEquals(1, members.size());

        Member member = members.get(0);
        assertEquals("Fredrik Berggren", member.getName());
        assertEquals("Skolgränd 8, 16819 Norrköping", member.getAddress());
        assertEquals("fredde@fakemail.se", member.getEmail());
        assertEquals("851020-6728", member.getPersonalNumber());
        assertEquals(LocalDate.of(2019,12,30), member.getMemberSince());
        assertEquals(LocalDate.of(2021,12,30), member.getLastPaid());
        assertEquals("Platina", member.getMembershipLevel());

    }
    @Test
    void readInvalidMemberFile() throws IOException {
        Path tempFile = Files.createTempFile("Member", ".txt");
        Files.writeString(tempFile, "Invalid;Five;Row;Missing;Fields\n" +
                "Jakob Lundin;Backgränd 19, 69618 Sandviken;jacke@fakemail.com;000718-8949;2020-07-10;2022-07-10;Standard\n");

        MemberFileReader reader = new MemberFileReader();

        List<Member> members = reader.loadMembers(tempFile.toString());

        assertEquals(1, members.size());

        Member member = members.get(0);
        assertEquals("Jakob Lundin", member.getName());
        assertEquals("000718-8949", member.getPersonalNumber());
        assertEquals(LocalDate.of(2020,7,10), member.getMemberSince());
        assertEquals(LocalDate.of(2022,7,10), member.getLastPaid());
        assertEquals("Standard", member.getMembershipLevel());
    }


}