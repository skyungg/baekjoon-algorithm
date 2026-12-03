import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int count = 0;
        
        for(int i = 0; i < 8; i++){
            String str = br.readLine();
            
            for(int j = 0; j < 8; j++){
                if((i+j)%2 == 0 && str.charAt(j) == 'F') count++;    // 행+열이 짝수일 때가 흰색
            }
        }

        // 정답 출력
        System.out.println(count);
    }
}