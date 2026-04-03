import java.io.File;
import java.io.IOException;
import java.util.*;
public class parkour {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(new File("parkour.in"));
        int N = s.nextInt();
        int K = s.nextInt();
        int[] dist = new int[N];
        for (int i = 0; i < N; i++) {
            dist[i] = s.nextInt();
        }
        Arrays.sort(dist);
        ArrayList<Integer> distances = new ArrayList<>();
        for (int i = 0; i < dist.length; i++) {
            for (int j = i + 1; j < dist.length; j++) {
                distances.add(Math.abs(dist[i] - dist[j]));
            }
        }
        Collections.sort(distances);
        System.out.println(distances.get(K - 1));
    }
}
