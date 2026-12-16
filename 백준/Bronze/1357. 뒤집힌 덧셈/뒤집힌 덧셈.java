import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String [] arr = br.readLine().split(" ");
		
		StringBuilder sb = new StringBuilder();
		sb.append(arr[0]);
		int rx = Integer.parseInt(sb.reverse().toString());
		
		sb = new StringBuilder();
		sb.append(arr[1]);
		int ry = Integer.parseInt(sb.reverse().toString());

		int sum = rx+ry;
		sb = new StringBuilder();
		sb.append(sum);
		
		System.out.println(Integer.parseInt(sb.reverse().toString()));
	}

}
