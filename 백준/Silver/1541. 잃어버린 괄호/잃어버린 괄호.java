import java.io.*;
import java.util.*;

/*
식은 ‘0’~‘9’, ‘+’, 그리고 ‘-’만으로 이루어져 있고 
-> +먼저 -는 그 다음
*/
public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String [] arr = br.readLine().split("-");    // - 기준으로 분리하기
        
        int result = 0;
        for(int i = 0; i < arr.length; i++){
            String [] tmp = arr[i].split("\\+");
            
            int sum = 0;
            for(int j = 0; j < tmp.length; j++){    // 다 더하기
                sum += Integer.parseInt(tmp[j]);
            }
            
            if(i != 0) result -= sum;
            else result += sum;
        }
        
        // 결과 출력
        System.out.println(result);
        
        
    }
}