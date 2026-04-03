import javax.xml.transform.Result;
import java.util.*;
public class sixponds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        sc.nextLine();
        while(N -- > 0) {
            int p = sc.nextInt();


            String message = sc.nextLine();

            message = switch (p) {
                case 1 -> firstPond(message);
                case 2 -> secondPond(message);
                case 3 -> thirdPond(message);
                case 4 -> fourthFifthPond(message);
                case 5 -> fourthFifthPond(message);
                case 6 -> sixthPond(message);
                default -> message;
            };

            System.out.println(message);
        }

    }



    public static String firstPond(String str) {
        return str.replaceAll("(?i)[a,e,i,o,u]","POND");
    }

    public static String secondPond(String str) {
        str = str.replaceAll("(?i)[a,e,i,u]","POND");
        str = str.replaceAll("O","_");
        return str;
    }

    public static String thirdPond(String str) {
        StringBuilder result = new StringBuilder();

        for(char c : str.toCharArray()) {
            if("aeiouAEIOU".indexOf(c) != -1) {
                double root = Math.sqrt((int) c);
                result.append(String.format("%.2f", root));
            } else {
                result.append(c);
            }

        }
        result.reverse();
        return result.toString();

    }

    public static String fourthFifthPond(String str) {
        return str;
    }

    public static String sixthPond(String str) {
        StringBuilder result = new StringBuilder();

        for(char c : str.toCharArray()) {
            if("aeiouAEIOU".indexOf(c) == -1 && Character.isLetter(c)) {
                if(c == 'a' || c == 'A') {
                    result.append(c);
                } else {
                    result.append((char) (c - 1));
                }
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}