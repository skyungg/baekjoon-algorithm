import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int n = 0; n < N; n++){
            for(int i = 0; i < n; i++){
                sb.append(" ");
            }
            for(int j = n; j < N; j++){
                sb.append("*");
            }
            sb.append("\n");    // 줄바꿈
        }
        
        // 출력
        System.out.println(sb);
        
    }
}