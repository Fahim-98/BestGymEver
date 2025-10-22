import BestGymEver.Member;
import BestGymEver.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {

    private MemberService memberService;
    private List<Member> members;

    @BeforeEach
    void setUp() {
        members = new ArrayList<>();

        // Aktiv medlem
        Member activeMember = new Member();
        activeMember.setName("Pia Johansson");
        activeMember.setPersonalNumber("361026-1822");
        activeMember.setLastPaid(LocalDate.now().minusMonths(6));
        members.add(activeMember);

        // Inaktiv medlem (betalade för över 1 år sedan)
        Member inactiveMember = new Member();
        inactiveMember.setName("Jakob Lundin");
        inactiveMember.setPersonalNumber("000718-8949");
        inactiveMember.setLastPaid(LocalDate.now().minusYears(2));
        members.add(inactiveMember);

        // Medlem precis på gränsen (exakt 1 år sedan)
        Member borderlineMember = new Member();
        borderlineMember.setName("Linda Nyberg");
        borderlineMember.setPersonalNumber("490827-3164");
        borderlineMember.setLastPaid(LocalDate.now().minusYears(1).plusDays(1));
        members.add(borderlineMember);

        memberService = new MemberService(members);
    }

    @Test
    void findMemberByName() {
        Member found = memberService.findMember("Pia Johansson");
        assertNotNull(found);
        assertEquals("Pia Johansson", found.getName());
        assertEquals("361026-1822", found.getPersonalNumber());
    }

    @Test
    void findMemberByNameCaseInsensitive() {
        Member found = memberService.findMember("pia johansson");
        assertNotNull(found);
        assertEquals("Pia Johansson", found.getName());
    }

    @Test
    void findMemberByPersonalNumber() {
        Member found = memberService.findMember("000718-8949");
        assertNotNull(found);
        assertEquals("Jakob Lundin", found.getName());
    }

    @Test
    void findMemberByPersonalNumberCaseInsensitive() {
        Member found = memberService.findMember("000718-8949");
        assertNotNull(found);
    }

    @Test
    void findMemberNotFound() {
        Member found = memberService.findMember("Okänd Person");
        assertNull(found);
    }

    @Test
    void isActiveMemberWithRecentPayment() {
        Member member = members.get(0); // Pia, betalade för 6 månader sedan
        assertTrue(memberService.isActiveMember(member));
    }

    @Test
    void isActiveMemberWithOldPayment() {
        Member member = members.get(1); // Jakob, betalade för 2 år sedan
        assertFalse(memberService.isActiveMember(member));
    }

    @Test
    void isActiveMemberOnBorderline() {
        Member member = members.get(2); // Linda, betalade för 1 år - 1 dag sedan
        assertTrue(memberService.isActiveMember(member));
    }

    @Test
    void isActiveMemberWithPaymentExactlyOneYearAgo() {
        Member member = new Member();
        member.setName("Herbert Jansson");
        member.setPersonalNumber("060201-4763");
        member.setLastPaid(LocalDate.now().minusYears(1));
        assertFalse(memberService.isActiveMember(member));
    }
}