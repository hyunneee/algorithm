import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static int n = 0, m = 0, cnt = 0, maxArea = 0;
    public static int[][] painting;
    public static boolean[][] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken()); 
        m = Integer.parseInt(st.nextToken());
        painting = new int[n+1][m+1];
        visited = new boolean[n+1][m+1];
        
        for(int i=0;i<n;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<m;j++){
                painting[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && painting[i][j] == 1){
                    bfs(i,j);
                }
            }
        }
        System.out.println(cnt);
        System.out.println(maxArea);
    }

    public static void bfs(int i, int j){
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        Queue<int[]> q = new ArrayDeque<>();
        visited[i][j] = true;
        q.add(new int[]{i,j});
        int tempArea = 1;
        while(!q.isEmpty()){
            int[] temp = q.poll();
            for(int d=0;d<4;d++){
                int tr = temp[0] + dir[d][0];
                int tc = temp[1] + dir[d][1];
                if(tr < 0 || tr >= n || tc < 0 || tc >= m) continue;
                if(visited[tr][tc]) continue;
                if(painting[tr][tc] == 0) continue;
                visited[tr][tc] = true;
                tempArea++;
                q.add(new int[]{tr,tc});
            }
        }
        maxArea = Math.max(maxArea, tempArea);
        cnt++;
    }
}
