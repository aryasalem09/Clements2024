import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
public class ordering {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner s = new Scanner(System.in);

        int tc = s.nextInt();
        s.nextLine();
        while(tc -- > 0) {
            String info[] = s.nextLine().split(" ");
            String[] newArr = new String[info.length];
            int count = 0;
            for(int i = 0; i<info.length-1; i++) {
                for(int j = i+1; j<info.length; j++) {
                    String current = info[i];
                //    System.out.println(current);
                    if(current.compareTo(info[j]) > 0) {
                        count++;
                        //swap items
                        info[i] = info[j];
                        info[j]=current;

                    }
                    System.out.println(Arrays.toString(info));
                }
            }

            System.out.println(count/2);

         //   System.out.println(Arrays.toString(newArr));
        }
    }
}
