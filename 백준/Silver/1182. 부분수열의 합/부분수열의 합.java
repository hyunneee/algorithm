import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static int[] arr = new int[21];
    public static int N, S, cnt;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        cnt = 0;
        backtracking(0,0,0);
        System.out.println(cnt);
    }

    public static void backtracking(int i, int tmp,int tcnt){
        if(i == N){
            if(tmp == S && tcnt > 0){
                cnt++;
            }
            return ;
        }
        backtracking(i+1, tmp+arr[i], tcnt + 1);
        backtracking(i+1, tmp, tcnt);
    }
}
