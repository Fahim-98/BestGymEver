import BestGymEver.Member;
import BestGymEver.PTFileWriter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PTFileWriterTest {

    private Path tempFile;
    private PTFileWriter writer;

    @BeforeEach
    void setUp() throws IOException {
        tempFile = Files.createTempFile("pt_log_test", ".txt");
        writer = new PTFileWriter(tempFile.toString());
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(tempFile);
    }

    @Test
    void logTrainingSingleMember() throws IOException {
        Member member = new Member();
        member.setName("Fredrik Berggren");
        member.setPersonalNumber("851020-6728");

        writer.logTraining(member);

        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(1, lines.size());

        String[] parts = lines.get(0).split(";");
        assertEquals(3, parts.length);
        assertEquals("Fredrik Berggren", parts[0]);
        assertEquals("851020-6728", parts[1]);
        assertEquals(LocalDate.now().toString(), parts[2]);
    }

    @Test
    void logTrainingMultipleMembers() throws IOException {
        Member member1 = new Member();
        member1.setName("Astrid Larsson");
        member1.setPersonalNumber("540815-4382");

        Member member2 = new Member();
        member2.setName("Gustaf Sjöberg");
        member2.setPersonalNumber("550726-4835");

        writer.logTraining(member1);
        writer.logTraining(member2);

        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(2, lines.size());
        assertTrue(lines.get(0).contains("Astrid Larsson"));
        assertTrue(lines.get(1).contains("Gustaf Sjöberg"));
    }

    @Test
    void logTrainingAppendsToExistingFile() throws IOException {
        // Skriv första gången
        Member member1 = new Member();
        member1.setName("Maria Lindström");
        member1.setPersonalNumber("680127-2300");
        writer.logTraining(member1);

        // Skriv andra gången
        Member member2 = new Member();
        member2.setName("Eva Johansson");
        member2.setPersonalNumber("940128-7025");
        writer.logTraining(member2);

        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(2, lines.size());
        assertTrue(lines.get(0).contains("Maria Lindström"));
        assertTrue(lines.get(1).contains("Eva Johansson"));
    }

    @Test
    void logTrainingWithCorrectDateFormat() throws IOException {
        Member member = new Member();
        member.setName("Johan Lundberg");
        member.setPersonalNumber("720917-6440");

        writer.logTraining(member);

        List<String> lines = Files.readAllLines(tempFile);
        String[] parts = lines.get(0).split(";");

        // Verifiera att datumet kan parsas
        assertDoesNotThrow(() -> LocalDate.parse(parts[2]));
        assertEquals(LocalDate.now(), LocalDate.parse(parts[2]));
    }
}