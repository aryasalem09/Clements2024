import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
public class painting {

}
/*public class painting {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner s = new Scanner(System.in);
        int tc = s.nextInt();
        while(tc --> 0) {
            String z = s.nextLine();
            String[] strings = z.split("");
            ArrayList<String> chars = new ArrayList<>(Arrays.asList(strings));
            for(int i = chars.indexOf(":"); i<chars.size(); i++){
                if(i==0){
                    chars.add(0, " ");
                    chars.remove(chars.indexOf(":"));
                }
                else
                    if(chars.get(i-1).equals(":")){
                    chars.add(i-1, " ");
                    chars.remove(chars.indexOf(":"));
                }
            }
            System.out.println(chars);
        }
    }
}*/
