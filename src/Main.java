import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File input = new File("src/judete.txt");

        try (Scanner sc = new Scanner(input);
             PrintWriter wr = new PrintWriter("src/output.txt")) {

            while (sc.hasNextLine()) {
                String linie = sc.nextLine();

                if (!linie.trim().isEmpty()) {
                    String[] v = linie.split(" ");

                    String codIso = v[0].trim();
                    String numeJudet = v[1].trim();
                    String regiuneDezv = v[2].trim();
                    int nrLoc = Integer.parseInt(v[3].trim());
                    int suprafata = Integer.parseInt(v[4].trim());

                    Judete j = new Judete(codIso, numeJudet, regiuneDezv, nrLoc, suprafata);
                    ///test
                    ///System.out.println(j);
                    ///posibilitatea de a afisa pe ecran
                    System.out.println(j);
                    wr.println(j.asCSVLine());
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void printSearc(){

    }
}