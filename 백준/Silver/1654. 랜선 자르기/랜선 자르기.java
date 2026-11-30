import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int K = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        
        long [] arr = new long[K];
        long left = 1;
        long right = 0;
        for(int i = 0; i < K; i++){
            arr[i] = Long.parseLong(br.readLine());
            right = Math.max(right, arr[i]);
        }
        
        long result = 0;
        while(left <= right){
            long mid = (left+right)/2;
            
            long cnt = 0;
            for(int i = 0; i < K; i++){
                if(arr[i] >= mid){
                    cnt += (arr[i]/mid);
                }
            }
            
            // 판단
            if(cnt >= N){
                result = Math.max(result, mid);
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        
        // 출력
        System.out.println(result);
        
    }
}