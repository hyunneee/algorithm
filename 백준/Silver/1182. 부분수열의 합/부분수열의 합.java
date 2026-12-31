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
        for(int i=0;i<(1<<N);i++){
            int sum = 0; int tcnt = 0;
            for(int j=0;j<N;j++){
                if((i & (1 << j)) > 0){
                    sum += arr[j];
                    tcnt++;
                }
            }
            if(sum == S && tcnt > 0) cnt++;
        }
        System.out.println(cnt);
    }
}
