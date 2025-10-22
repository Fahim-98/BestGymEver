package BestGymEver;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberService {

    private final List<Member> members = new ArrayList<>();

    public MemberService(List<Member> members) {
        this.members.addAll(members);
    }

    // sök på namn ELLER personnummer
    public Member findMember(String input) {
        return members.stream().filter(member -> member.getName()
                .equalsIgnoreCase(input) || member.getPersonalNumber()
                .equalsIgnoreCase(input))
                .findFirst()
                .orElse(null);

    } // retunera true om senaste betalning är < 1 år gammal
    public boolean isActiveMember(Member member) {
        return member.getLastPaid().isAfter(LocalDate.now().minusYears(1));
    }

}
