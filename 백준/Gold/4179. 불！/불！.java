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
        int R = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        char[][] miro = new char[R+1][C+1];
        int[][] dist = new int[R+1][C+1];
        int[][] jdist = new int[R+1][C+1];
        Queue<int[]> q = new ArrayDeque<>();
        Queue<int[]> jihoon = new ArrayDeque<>();
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
        
        for(int i=0;i<R;i++){
            String str = br.readLine();
            Arrays.fill(dist[i], -1);
            Arrays.fill(jdist[i], -1);
            for(int j=0;j<C;j++){
                miro[i][j] = str.charAt(j);
                if(miro[i][j] == 'F'){
                    dist[i][j] = 0;
                    q.add(new int[]{i,j,0});
                } else if(miro[i][j] == 'J'){
                    jdist[i][j] = 0;
                    jihoon.add(new int[]{i,j,0});
                }
            }
        }
        
        while(!q.isEmpty()){
            int[] temp = q.poll();
            for(int d=0;d<4;d++){
                int tr = temp[0] + dir[d][0];
                int tc = temp[1] + dir[d][1];
                int tval = temp[2];
                if(tr < 0 || tr >= R  || tc < 0 || tc >= C) continue;
                if(miro[tr][tc] == '#') continue;
                if(dist[tr][tc] >= 0) continue;
                dist[tr][tc] = tval + 1;
                q.add(new int[]{tr,tc,tval+1});
            }
        }
        int val = -1;
        while(!jihoon.isEmpty()){
            int[] temp = jihoon.poll();
            if(temp[0] == 0 || temp[0] == R-1 || temp[1] == 0 || temp[1] == C-1){
                val = jdist[temp[0]][temp[1]] + 1;
                break;
            }
            for(int d=0;d<4;d++){
                int tr = temp[0] + dir[d][0];
                int tc = temp[1] + dir[d][1];
                int tval = temp[2];
                if(tr < 0 || tr >= R  || tc < 0 || tc >= C) continue;
                if(miro[tr][tc] == '#') continue;
                if(dist[tr][tc] != -1 && dist[tr][tc] <= tval + 1) continue;
                if(jdist[tr][tc] >= 0) continue;
                jdist[tr][tc] = tval + 1;
                jihoon.add(new int[]{tr,tc,tval+1});
            }
        }
        System.out.println((val == -1) ? "IMPOSSIBLE" : val);
    }
}
