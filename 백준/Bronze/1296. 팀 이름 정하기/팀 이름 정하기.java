import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String name = br.readLine();
        int N = Integer.parseInt(br.readLine());

        int max = -1;
        String result = "";

        for (int i = 0; i < N; i++) {
            String team = br.readLine();
            String str = name + team;

            int L = 0, O = 0, V = 0, E = 0;

            for (int j = 0; j < str.length(); j++) {
                char c = str.charAt(j);

                if (c == 'L') L++;
                else if (c == 'O') O++;
                else if (c == 'V') V++;
                else if (c == 'E') E++;
            }

            int score = ((L + O) * (L + V) * (L + E)
                       * (O + V) * (O + E) * (V + E)) % 100;

            if (score > max) {
                max = score;
                result = team;
            } else if (score == max) {
                if (team.compareTo(result) < 0) {
                    result = team;
                }
            }
        }

        System.out.println(result);
    }
}