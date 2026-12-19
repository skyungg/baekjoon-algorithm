import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int sum = 0;
		int minValue = Integer.MAX_VALUE;
		
		for(int i = 0; i < 7; i++) {
			int num = Integer.parseInt(br.readLine());
			if(num%2 != 0) {
				sum += num;
				minValue = Math.min(minValue, num);
			}
		}
		
		StringBuilder sb = new StringBuilder();
		if(sum == 0) {
			sb.append(-1);
		}else {
			sb.append(sum+"\n"+minValue);
		}
		// 출력
		System.out.println(sb);

	}

}
