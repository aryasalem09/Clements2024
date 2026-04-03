import java.io.File;
import java.io.IOException;
import java.util.*;
public class scrolls {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(new File("painting.in"));
        int tc = s.nextInt();
        while(tc --> 0) {
            String z = s.nextLine();
            char[] arr = z.toCharArray();
            boolean YES = false;
            ArrayList<Character> nArr = new ArrayList<>();
            for (int i = 0; i < arr.length; i++) {
                nArr.add(arr[i]);
            }
            /*for (int i = 0; i < nArr.size(); i++) {
                if () {

                }
            }*/
            if (nArr.size() % 2 != 0) {
                YES = false;
            }
        }
    }
}
