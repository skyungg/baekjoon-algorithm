import java.io.*;
import java.util.*;

public class Main{
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        int [] arr = new int[N];
        
        for(int i = 0; i < N; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        
        Arrays.sort(arr);    // 오름차순 정렬
        int limit = Integer.MIN_VALUE;    // 하중 최댓값
        for(int i = 0; i < N; i++){
            limit = Math.max(limit, arr[i]*(N-i));
        }
        
        
        System.out.println(limit);
    }
}