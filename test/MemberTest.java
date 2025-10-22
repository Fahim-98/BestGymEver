import BestGymEver.Member;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MemberTest {

    @Test
    void activeMemberTest() {
        Member m = new Member(
                "Pia Johansson",
                "Idrottsvägen 1, 77845 Landskrona",
                "anne31@fakemail.de",
                "361026-1822",
                LocalDate.of(2024, 7, 18),
                LocalDate.of(2025, 7, 18),
                "Platina");

        // Testa att alla fält är korrekt satta
        assertEquals("Pia Johansson", m.getName());
        assertEquals("Idrottsvägen 1, 77845 Landskrona", m.getAddress());
        assertEquals("anne31@fakemail.de", m.getEmail());
        assertEquals("361026-1822", m.getPersonalNumber());
        assertEquals(LocalDate.of(2024, 7, 18), m.getMemberSince());
        assertEquals(LocalDate.of(2025, 7, 18), m.getLastPaid());
        assertEquals("Platina", m.getMembershipLevel());
    }

    @Test
    void inactiveMemberTest() {
        Member m = new Member(
                "Jakob Lundin",
                "Backgränd 19, 69618 Sandviken",
                "jacke@fakemail.com",
                "000718-8949",
                LocalDate.of(2020, 7, 10),
                LocalDate.of(2022, 7, 10),
                "Standard");

        // Testa att alla fält är korrekt satta
        assertEquals("Jakob Lundin", m.getName());
        assertEquals("Backgränd 19, 69618 Sandviken", m.getAddress());
        assertEquals("jacke@fakemail.com", m.getEmail());
        assertEquals("000718-8949", m.getPersonalNumber());
        assertEquals(LocalDate.of(2020, 7, 10), m.getMemberSince());
        assertEquals(LocalDate.of(2022, 7, 10), m.getLastPaid());
        assertEquals("Standard", m.getMembershipLevel());
    }

    @Test
    void memberWithSetters() {
        Member m = new Member();

        m.setName("Maria Holmberg");
        m.setAddress("Fabriksgatan 4, 54886 Borlänge");
        m.setEmail("maria@fakemail.se");
        m.setPersonalNumber("480120-5578");
        m.setMemberSince(LocalDate.of(2021, 7, 6));
        m.setLastPaid(LocalDate.of(2024, 7, 6));
        m.setMembershipLevel("Platina");

        assertEquals("Maria Holmberg", m.getName());
        assertEquals("Fabriksgatan 4, 54886 Borlänge", m.getAddress());
        assertEquals("maria@fakemail.se", m.getEmail());
        assertEquals("480120-5578", m.getPersonalNumber());
        assertEquals(LocalDate.of(2021, 7, 6), m.getMemberSince());
        assertEquals(LocalDate.of(2024, 7, 6), m.getLastPaid());
        assertEquals("Platina", m.getMembershipLevel());
    }

}