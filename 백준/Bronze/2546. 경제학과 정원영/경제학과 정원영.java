import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        StringBuilder sb = new StringBuilder();
        for(int t = 0; t < T; t++){
            br.readLine();    // 빈줄
            
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            
            int [] cStu = new int[N];
            int [] bStu = new int[M];
            
            long cSum = 0;
            long bSum = 0;
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < N; i++){
                cStu[i] = Integer.parseInt(st.nextToken());
                cSum += cStu[i];
            }
            
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < M; i++){
                bStu[i] = Integer.parseInt(st.nextToken());
                bSum += bStu[i];
            }
            
            double cAvg = cSum / (double)N;    // c언어 평균
            double sAvg = bSum / (double)M;    // 경제 평균
            
            
            int result = 0;
            for(int i = 0; i< N; i++){
                if( sAvg <  cStu[i] && cStu[i] < cAvg) result++;
            }
            
            // 결과 출력
            sb.append(result+"\n");
            
        }
        
        // 출력
        System.out.println(sb);
    }
}