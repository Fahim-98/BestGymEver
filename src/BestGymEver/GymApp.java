import BestGymEver.Member;
import BestGymEver.MemberFileReader;
import BestGymEver.MemberService;
import BestGymEver.PTFileWriter;
// Här ska programmet:
//    // 1. läsa in filen med MemberFileReader
//    // 2. fråga användaren om namn/personnummer
//    // 3. anropa MemberService för att hitta medlem
//    // 4. avgöra kategori
//    // 5. skriva ut resultat
//    // 6. logga träning om personen är aktiv


void main() {

    String memberFile = "src/BestGymEver/gym_medlemmar.txt";
    String ptFile = "src/BestGymEver/pt_log.txt";

    try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

        MemberFileReader fileReader = new MemberFileReader();
        List<Member> members = fileReader.loadMembers(memberFile);

        MemberService memberService = new MemberService(members);
        PTFileWriter logger = new PTFileWriter(ptFile);

        System.out.println("Ange namn eller personnummer: ");
        String input = reader.readLine();

        Member member = memberService.findMember(input);

        if (member == null) {
            System.out.println("Personen är obehörig.");
        }
        else if (memberService.isActiveMember(member)) {
            System.out.println(member.getName() + " är en AKTIV Medlem (" + member.getMembershipLevel() + ")");
            logger.logTraining(member);
        }
        else {
            System.out.println(member.getName() + " är en FÖRE DETTA Medlem.");
        }

    } catch (IOException e) {
        System.err.println("Ett fel uppstod: " + e.getMessage());
    }
}