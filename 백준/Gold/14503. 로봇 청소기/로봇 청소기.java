import java.io.*;
import java.util.*;

/*
    (구) 로봇 청소기가 작동을 시작한 후 작동을 멈출 때까지 청소하는 칸의 개수를 출력
    
*/

public class Main{
    static int N, M;
    static int [][] map;
    static int count;
    static int [] dx = {-1, 0, 1, 0};    // 북, 동, 남, 서
    static int [] dy = {0, 1, 0, -1};
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());    // 행
        M = Integer.parseInt(st.nextToken());    // 열
        map = new int[N][M];
        
        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());    // 초기 행
        int c = Integer.parseInt(st.nextToken());    // 초기 열
        int d = Integer.parseInt(st.nextToken());    // 초기 방향
        
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        count = 0;    // 청소한 칸의 개수
        // 청소기 돌리기
        simulation(r, c, d);
        
        // 결과 출력
        System.out.println(count);
        
    }
    
    static void simulation(int sx, int sy, int sd){
        if(map[sx][sy] == 0){
            map[sx][sy] = 2;    // 청소 표시
            count++;    // 청소한 방의 개수 증가
        }

        // 반시계방향 탐색
        int nextDir = sd;
        for(int i = 0; i < 4; i++){
            nextDir = (3+nextDir)%4;
            
            int tx = sx + dx[nextDir];
            int ty = sy + dy[nextDir];
            
            if(isRange(tx, ty) && map[tx][ty] == 0){    // 범위 내 위치 + 아직 청소 안 함
                simulation(tx, ty, nextDir);
                return;
            }
        }
        
        // 4방향 다 돌았을 때 -> 후진하기
        int bx = sx;    // 현재 위치
        int by = sy;
        if(sd==0) { // 북쪽 -> 남쪽으로
            bx += dx[2];
            by += dy[2];
        }else if(sd==1) {    // 동쪽 -> 서쪽으로
            bx += dx[3];
            by += dy[3];
        }else if(sd==2) {// 남쪽 -> 북쪽으로
            bx += dx[0];
            by += dy[0];
        }else{    // 서쪽 -> 동쪽으로
            bx += dx[1];
            by += dy[1];
        }
            
        if(!isRange(bx, by)) return;    // 범위 밖 = 벽 -> 종료
        if(map[bx][by] == 1) return;    // 벽 -> 종료
        
        simulation(bx, by, sd);
    }
    
    static boolean isRange(int x, int y){
        if(x >= 0 && x < N && y >= 0 && y < M){    // 범위 내 위치
            return true;
        }
        
        return false;
    }
}