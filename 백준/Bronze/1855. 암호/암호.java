import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int K = Integer.parseInt(br.readLine());
        String str = br.readLine();
        
        // 행 개수만큼 자르기
        int row = str.length()/K;
        String [] arr = new String[row];
        int idx = 0;
        for(int i = 0; i < row; i++){
            arr[i] = str.substring(idx, idx+K);
            idx += K;
        }
        
        StringBuilder sb = new StringBuilder();
        for(int col = 0; col < K; col++){    // 열만큼 재생하기
            for(int r = 0; r < row; r++){
                if(r%2 == 0){    // 짝수행 -> 맨 앞 요소 가져오기
                    sb.append(arr[r].charAt(col));
                }else{    // 홀수행 -> 맨 뒤 요소 가져왹
                    sb.append(arr[r].charAt(K - col -1));
                }
            }
        }

        // 결과 출력
        System.out.println(sb.toString());
        
        
    }
}