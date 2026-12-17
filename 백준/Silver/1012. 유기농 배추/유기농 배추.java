import java.io.*;
import java.util.*;

public class Main {
	static int N, M;
	static int [][] map;
	static int [] dx = {-1, 0, 1, 0};
	static int [] dy = {0, 1, 0, -1};
	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		for(int t = 0; t < T; t++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			M = Integer.parseInt(st.nextToken());	// 가로(열)
			N = Integer.parseInt(st.nextToken());	// 세로(행)
			int K = Integer.parseInt(st.nextToken());
			
			map = new int[N][M];
			for(int k = 0; k < K; k++) {
				st = new StringTokenizer(br.readLine());
				
				int y = Integer.parseInt(st.nextToken());	// 열
				int x = Integer.parseInt(st.nextToken());	// 행
				
				map[x][y] = 1;
				
			}
			
			// 탐색
			int count = 0;
			for(int i = 0; i < N; i++) {
				for(int j = 0; j < M; j++) {
					if(map[i][j] == 1) {
						dfs(i, j);
						count++;
					}
				}
			}
				
			sb.append(count+"\n");
			
		}
		
		// 정답출력
		System.out.println(sb);
	}
	
	static void dfs(int x, int y) {
		map[x][y] = -1;
		
		for(int i = 0; i < 4; i++) {
			int tx = x + dx[i];
			int ty = y + dy[i];
			
			if(isRange(tx, ty) && map[tx][ty] == 1) {
				dfs(tx, ty);
			}
		}
	}
	
	static boolean isRange(int x, int y) {
		return x >= 0 && x < N && y >= 0 && y < M;
	}

}
