import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void printStudents(Map<Integer, Judete> studentiMap){
        try (FileWriter wr = new FileWriter("src/iesire.txt")) {
            for (Judete s : studentiMap.values())
            {
                wr.write(s.asCSVLine());
                wr.write(System.lineSeparator());
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
