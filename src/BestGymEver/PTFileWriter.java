package BestGymEver;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class PTFileWriter {

    private final String logFilepath;

    public PTFileWriter(String logFilepath) {
        this.logFilepath = logFilepath;
    }
    // this.name = name;
    //        this.personalNumber = personalNumber;
    //        this.address = address;
    //        this.email = email;
    //        this.memberSince = memberSince;
    //        this.membershipLevel = membershipLevel;
    //        this.lastPaid = lastPaid;

    public void logTraining(Member member) {
        try (FileWriter fw = new FileWriter(logFilepath, true)){
            fw.write(member.getName() + ";" +
                    member.getPersonalNumber() + ";" +
                    LocalDate.now() + "\n");
        }catch (IOException e) {
            IO.println("Kunde inte skriva till loggfilen. ");

            e.printStackTrace();
        }
    }

}
