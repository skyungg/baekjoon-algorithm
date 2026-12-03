import java.io.*;
import java.util.*;

public class Main{
    static int N;
    static int [][] graph;
    static StringBuilder sb = new StringBuilder();
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int V = Integer.parseInt(st.nextToken());
        
        graph = new int[N+1][N+1];
        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
                
            graph[a][b] = 1;
            graph[b][a] = 1;
        }
        
        dfs(V, new boolean[N+1]);
        sb.append("\n");
        bfs(V);
        
        // 결과 출력
        System.out.println(sb);
        
    }
    
    static void dfs(int start, boolean [] visited){
        sb.append(start+" ");
        visited[start] = true;
        
        for(int i = 1; i <= N; i++){
            if(graph[start][i] == 1 && !visited[i]){
                dfs(i, visited);
            }
        }
        
        return;
    }
    
    static void bfs(int start){
        boolean [] visited = new boolean[N+1];
        Queue<Integer> que = new LinkedList<>();
        que.add(start);
        visited[start] = true;
        
        while(!que.isEmpty()){
            int point = que.poll();
            sb.append(point+" ");
            
            for(int i = 1; i <= N; i++){
                if(graph[point][i] == 1 && !visited[i]){
                    que.add(i);
                    visited[i] = true;
                }
            }
        }
    }
}