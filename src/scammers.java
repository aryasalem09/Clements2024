import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
public class scammers {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(new File("scammers.dat"));
        int tc = s.nextInt();
        s.nextLine();
        while(tc --> 0) {
            String z = s.nextLine();
            String[] strings = z.split(": ");
            boolean scam = false;
            if(strings.length>1) {
                if (strings[1].toLowerCase().contains("s") && strings[1].contains("c") && strings[1].contains("a") && strings[1].contains("m")) {
                    scam = true;
                }
                if (scam) {
                    System.out.println(strings[0] + " is a scammer!");
                } else {
                    System.out.println(strings[0] + " is safe to text.");
                }
            }
        }
    }
}
