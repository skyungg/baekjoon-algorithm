import java.io.*;
import java.util.*;

/*
 * (구) A -> B 최소 비용구하기
 * 이때, 가중치가 다 다름 -> 다익스트라.
 * 출발지점 부터 bfs 돌리기.
 * 이때, 각 위치 도달하는데 최소 거리 인지 확인하면서 갱신하기
 * 최소 도착해도, pq가 끝날때까지 돌려야하지 않을까 싶음.
 * */
public class Main {
	static int N, M;
	static List<List<int[]>> graph;
	static int [] dis;
	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		int M = Integer.parseInt(br.readLine());
		
		graph = new ArrayList<>();
		for(int i = 0; i <= N; i++) graph.add(new ArrayList<>());
		
		StringTokenizer st;
		for(int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());	// 출발
			int b = Integer.parseInt(st.nextToken());	// 도착
			int c = Integer.parseInt(st.nextToken());	// 비용

			graph.get(a).add(new int [] {b, c});
		}
		
		st = new StringTokenizer(br.readLine());
		int A = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());
		
		dis = new int[N+1];
		Arrays.fill(dis, Integer.MAX_VALUE);
		dijkstra(A, B);
		
		// 정답 출력
		System.out.println(dis[B]);
		
	}
	
	static void dijkstra(int start, int end) {
		PriorityQueue<int []> pq = new PriorityQueue<>((a, b) -> a[1]-b[1]);	// 거리 순으로 정렬?
		
		dis[start] = 0;
		pq.add(new int [] {start, 0});
		
		while(!pq.isEmpty()) {
			int [] point = pq.poll();
			
			if(point[1] > dis[point[0]]) continue;	// 이미 최솟값 조건을 만족하지 못함. -> 쓸모 없음.
			if(point[0] == end) continue;
			
			List<int []> tmp = graph.get(point[0]);
			for(int i = 0; i < tmp.size(); i++) {
				int nextTarget = tmp.get(i)[0];	// 이동할 정점
				int newDis = point[1] + tmp.get(i)[1];	// 해당 정점까지의 거리
				
				if(dis[nextTarget] > newDis) {
					dis[nextTarget] = newDis;
					pq.add(new int[] {nextTarget, newDis});
				}
			}
			
		}
		
	}

}
