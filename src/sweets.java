import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
public class sweets {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner s = new Scanner(new File("sweets.in"));
        int tc = s.nextInt();
        double sweettol = s.nextDouble();
        double cost = 0;
        ArrayList<Double> price = new ArrayList<>();
        ArrayList<Double> sweet = new ArrayList<>();
        for(int i = 0; i<tc; i++){
            String name = s.next();
            price.add(s.nextDouble());
            sweet.add(s.nextDouble());
        }
        for(int i = 0; i < sweet.size(); i++){
            if(sweet.get(i) <= sweettol){
                cost+= price.get(i);
            }
        }
        System.out.print("$");
        System.out.printf("%.3f" , cost);
    }
}
