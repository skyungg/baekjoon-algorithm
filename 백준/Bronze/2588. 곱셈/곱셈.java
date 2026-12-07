import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int A = Integer.parseInt(br.readLine());
        int B = Integer.parseInt(br.readLine());
        
        int res = A*B;
        // B 숫자 분리하기
        int [] arr = new int[3];
        int idx = 0;
        while(idx < 3){
            arr[idx] = B%10;
            B /= 10;
            idx++;
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 3; i++){
            int result = arr[i]*A;
            sb.append(result+"\n");
        }
        
        
        sb.append(res);
        
        // 출력
        System.out.println(sb);
    }
}