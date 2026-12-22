import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[][] miro = new int[N+1][M+1];
        boolean[][] visited = new boolean[N+1][M+1];
        for(int i=0;i<N;i++){
            String str = br.readLine();
            for(int j=0;j<M;j++){
                miro[i][j] = str.charAt(j) - '0';
            }
        }

        Queue<int[]> q = new ArrayDeque<>();
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        int answer = 0;
        visited[0][0] = true;
        q.add(new int[]{0,0,1});
        while(!q.isEmpty()){
            int[] temp = q.poll();
            if(temp[0] == (N-1) && temp[1] == (M-1)) {
                answer = temp[2];
                break;
            }
            for(int d=0;d<4;d++){
                int tr = temp[0] + dir[d][0];
                int tc = temp[1] + dir[d][1];
                int val = temp[2];
                if(tr < 0 || tr >= N || tc < 0 || tc >= M) continue;
                if(visited[tr][tc]) continue;
                if(miro[tr][tc] == 0) continue;
                visited[tr][tc] = true;
                q.add(new int[]{tr,tc,val+1});
            }
        }
        System.out.println(answer);
    }
}
