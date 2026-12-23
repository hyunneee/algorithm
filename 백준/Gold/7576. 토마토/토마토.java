import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static int N, M;
    public static int[][] tomatoes = new int[1001][1001];
    public static int[][] dist;
    public static int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        Queue<int[]> q = new ArrayDeque<>();
        dist = new int[N+1][M+1];
        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            Arrays.fill(dist[i], -1);
            for(int j=0;j<M;j++){
                tomatoes[i][j] = Integer.parseInt(st.nextToken());
                if(tomatoes[i][j] == 1){
                    dist[i][j] = 0;
                    q.add(new int[]{i,j,0});
                }
                if(tomatoes[i][j] == -1){
                    dist[i][j] = 0;
                }
            }
        }

        while(!q.isEmpty()){
            int[] temp = q.poll();
            for(int d=0;d<4;d++){
                int tr = temp[0] + dir[d][0];
                int tc = temp[1] + dir[d][1];
                int tval = temp[2];
                if(tr < 0 || tr >= N || tc < 0 || tc >= M) continue;
                if(tomatoes[tr][tc] == 1 || tomatoes[tr][tc] == -1) continue;
                tomatoes[tr][tc] = 1;
                dist[tr][tc] = tval+1;
                q.add(new int[]{tr,tc,tval+1});
            }
        }        

        Boolean isPossible = true;
        int maxVal = 0;
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(dist[i][j] == -1){
                    isPossible = false;
                    maxVal = -1;
                    break;
                }
                maxVal = Math.max(maxVal, dist[i][j]);
            }
            if(!isPossible) break;
        }
        System.out.println(maxVal);
    }
}
