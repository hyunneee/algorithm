import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static int[][] arr = {{0,1},{2,3}};
    public static int[] pow = new int[16];
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        pow[0] = 1;
        for(int i=1;i<=N;i++){
            pow[i] = pow[i-1] * 2;
        }
        int val  = find(N,r,c);
        System.out.println(val);
    }

    public static int find(int n, int r, int c){
        if(n == 1){
            return arr[r][c];
        }
        int k = 2*(r/pow[n-1]) + c/pow[n-1];
        return k * (pow[n-1]*pow[n-1]) + find(n-1,r%pow[n-1], c%pow[n-1]);       
    }
}
