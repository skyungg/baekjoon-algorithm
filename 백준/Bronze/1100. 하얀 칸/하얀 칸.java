import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = 8;
        String [][] map = new String[n][n];
        
        for(int i = 0; i < n; i++){
            map[i] = br.readLine().split("");
        }
        
        int count = 0;
        for(int i = 0; i < n; i++){
            if(i%2 == 0){    // 흰색 시작
               for(int j = 0; j < n; j++){
                   if(j%2 == 0 && map[i][j].equals("F")){
                       count++;
                   }
               }
            }else{    // 검은색 시작
                for(int j = 0; j < n; j++){
                   if(j%2 != 0 && map[i][j].equals("F")){
                       count++;
                   }
               }
            }
        }
        
        // 정답 출력
        System.out.println(count);
    }
}