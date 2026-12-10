import java.io.*;
import java.util.*;

/*
    (구) 만들 수 있는 식의 결과가 최대인 것과 최소인 것
    (주의) 식의 계산은 연산자 우선 순위를 무시하고 앞에서부터 진행
    연산자의 개수 -> n-1
    연산자에 대한 순열을 만들어서 모든 순열 탐방하면서 돌기.
*/
public class Main{
    static int N;
    static int [] A;
    static int maxSum = Integer.MIN_VALUE;
    static int minSum = Integer.MAX_VALUE;
    
    static char [] op = {'+', '-', '*', '/'};    // 홀수: -, /, 짝수: +, *
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        A = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++){
            A[i] = Integer.parseInt(st.nextToken());
        }
        
        int [] arr = new int[4];    // 연산자 개수 저장 배열
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < 4; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        permutation(arr, A[0], 1);    //현재 남아있는 op개수, 현재까지 구한 값, 수열의 현재 인덱스    
        
        // 결과 출력
        System.out.println(maxSum);
        System.out.println(minSum);
    }
    
    static void permutation(int [] count, int sum, int curIdx){
        if(curIdx == N){
            // 연산자 모두 다 씀.
            maxSum = Math.max(maxSum, sum);
            minSum = Math.min(minSum, sum);
            
            return;
        }
        
        // 덧셈(+)의 개수, 뺄셈(-)의 개수, 곱셈(×)의 개수, 나눗셈(÷)
        for(int i = 0; i < 4; i++){
            if(count[i] > 0){    // 현재 연산자 남아 있음.
                if(i == 0){    // 덧셈
                    count[i]--;
                    permutation(count, sum+A[curIdx], curIdx+1);
                    count[i]++;
                }else if(i == 1){    // 뺄셈
                    count[i]--;
                    permutation(count, sum-A[curIdx], curIdx+1);
                    count[i]++;
                }else if(i == 2){    // 곱셈
                    count[i]--;
                    permutation(count, sum*A[curIdx], curIdx+1);
                    count[i]++;
                }else if(i == 3){    // 나눗셈
                    count[i]--;
                    permutation(count, sum/A[curIdx], curIdx+1);
                    count[i]++;
                }                
            }
        }
    }
}