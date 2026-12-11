import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int t = 0; t < T; t++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int target = Integer.parseInt(st.nextToken());
            String str = st.nextToken();
            int len = str.length();
            String tmp = str.substring(0, target-1) + str.substring(target, len);
            sb.append(tmp+"\n");
        }
        
        // 결과 출력
        System.out.println(sb);
        
    }
}