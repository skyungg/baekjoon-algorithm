import java.io.*;
import java.util.*;

/*
    동생을 찾을 수 있는 가장 빠른 시간이 몇 초 후인지 구하는
    : bfs?
*/

public class Main{
    static int N;
    static int K;
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        
        System.out.println(bfs());
       
    }
    
    static int bfs(){
        int result = 0;
        boolean [] visited = new boolean[100001];
        Queue<int []> que = new LinkedList<>();
        que.add(new int[]{N, 0});    // 현재 위치 걸린 시간
        
        visited[N] = true;
        
        while(!que.isEmpty()){
            int [] point = que.poll();
            
            if(point[0] == K){        // K도착
                result = point[1];
                break;
            }
            
            for(int i = 0; i < 3; i++){
                int tn;
                if(i == 0){
                    tn = point[0]-1;
                }else if(i == 1){
                    tn = point[0]+1;
                }else{
                    tn = point[0]*2;
                }
                
                // 범위 체크
                if(tn >= 0 && tn <= 100000){
                    if(!visited[tn]){
                        que.add(new int [] {tn, point[1]+1});
                        visited[tn] = true;
                    }
                }
            }
        }
        
        // 결과 return
        return result;
        
    }
}