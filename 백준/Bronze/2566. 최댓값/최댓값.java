import java.io.*;
import java.util.*; 
public class Main {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int sx = 0;
		int sy = 0;
		int maxNum = -1;
		
		for(int i = 0; i < 9; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			for(int j = 0; j < 9; j++) {
				int num = Integer.parseInt(st.nextToken());
				
				if(maxNum < num) {
					maxNum = num;
					sx = i+1;
					sy = j+1;
				}
			}
		}
		
		// 출력
		StringBuilder sb = new StringBuilder();
		sb.append(maxNum+"\n"+sx+" "+sy);
		System.out.println(sb);

	}

}
