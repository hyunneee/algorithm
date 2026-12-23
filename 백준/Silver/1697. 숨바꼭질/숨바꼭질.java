import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[] vis = new int[100001];
        Queue<Integer> q = new ArrayDeque<>();
        Arrays.fill(vis, -1);
        q.add(N);
        while(!q.isEmpty()){
            int temp = q.poll();
            if(temp == K) break;
            if(temp-1 >= 0 && vis[temp-1] == -1){
                vis[temp-1] = vis[temp] + 1;
                q.add(temp-1);
            }             
            if(temp+1 <= 100000 && vis[temp+1] == -1){
                vis[temp+1] = vis[temp] + 1;
                q.add(temp+1);
            } 
            if(temp*2 <= 100000 && vis[temp*2] == -1){
                vis[temp*2] = vis[temp] + 1;
                q.add(temp*2);
            }
        }
        System.out.println(vis[K]+1);
    }
}
