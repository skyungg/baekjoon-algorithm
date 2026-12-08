import java.io.*;
import java.util.*;

public class Main{
    static int N, M, H;
    static int [][][] map;
    static Queue<int []> que = new LinkedList<>();    // 익은 토마토 좌표들
    static int count;
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        M = Integer.parseInt(st.nextToken());    // 열
        N = Integer.parseInt(st.nextToken());    // 행
        H = Integer.parseInt(st.nextToken());    // 높이
        
        map = new int[H][N][M];
        
        count = 0;    // 익지 않은 토마토 개수
        for(int h = 0; h < H; h++){
            for(int i = 0; i < N; i++){
                st = new StringTokenizer(br.readLine());
                
                for(int j = 0; j < M; j++){
                    map[h][i][j] = Integer.parseInt(st.nextToken());
                    
                    if(map[h][i][j] == 1){    // 익은 토마토
                        que.add(new int []{h, i, j, 0});
                    }else if(map[h][i][j] == 0){    // 익지 않은 토마토
                        count++;
                    }
                }
            }
        }
        
        int result = 0;
        if(count > 0){    // 안 익은 토마토 존재
            result = bfs();
        }
        
        // 결과 출력
        System.out.println(result);
        
    }
    
    static int bfs(){
        int days = 0;    // 경과 날짜
        int [] dx = {0, 0, -1, 0, 1, 0};    // 위, 아래
        int [] dy = {0, 0, 0, 1, 0, -1};
        int [] dh = {1, -1, 0, 0, 0, 0};
        
        while(!que.isEmpty()){
            if(count == 0){    // 모든 토마토 다 익힘.
                return days;
            }
            
            int [] point = que.poll();
            days = Math.max(days, point[3]+1);
            
            boolean flag = false;
            for(int i = 0; i < 6; i++){
                int th = point[0] + dh[i];
                int tx = point[1] + dx[i];
                int ty = point[2] + dy[i];
                
                if(th >= 0 && th < H && tx >= 0 && tx < N && ty >= 0 && ty < M){
                    if(map[th][tx][ty] == 0){    // 인접 토마토 중, 안 익은 토마토 발견
                        map[th][tx][ty] = 1;
                        que.add(new int [] {th, tx, ty, point[3]+1});
                        count--;    // 안 익은 토마토 감소
                        
                    }
                }
            }
        }
        
        // 결과 반환 (익히지 못한 토마토 존재)
        return -1;
    }
}