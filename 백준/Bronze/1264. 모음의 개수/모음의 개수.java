import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        char [] arr = {'a', 'e', 'i', 'o', 'u'};
        
        StringBuilder sb = new StringBuilder();
        while(true){
            String str = br.readLine();
            
            if(str.equals("#")) break;    // 반복문 종료
            
            // 문장->소문자로 변환
            str = str.toLowerCase();
            
            int count = 0;
            // 모음판별
            for(int i = 0; i< str.length(); i++){
                char target = str.charAt(i);
                for(char ch : arr){
                    if(ch == target) {
                        count++;
                        break;
                    }
                }
            }
            
            sb.append(count+"\n");
        }
        
        // 결과 출력
        System.out.println(sb);
    }
}