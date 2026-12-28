import java.util.Scanner;

public class Main {
    public static int[][] narr = new int[16][16];
    public static int N, cnt = 0;
    public static int[][] dir = {{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        backtracking(1);
        System.out.println(cnt);
    }

    public static void backtracking(int k){
        if(k > N){
            cnt++;
            return ;
        }
        for(int i=1;i<=N;i++){
            boolean isAvailable = true;
            if(narr[k][i] == 0 && isAvailable){
                for(int d=0;d<8;d++){
                    int tr = k + dir[d][0];
                    int tc = i + dir[d][1];
                    while(tr > 0 && tr <= N && tc > 0 && tc <= N){
                        if(narr[tr][tc] == 1){
                            isAvailable = false;
                            break;
                        }
                        tr += dir[d][0];
                        tc += dir[d][1];
                    }
                    if(!isAvailable){
                        break;
                    }
                }
                if(isAvailable){
                    narr[k][i] = 1;
                    backtracking(k+1);
                    narr[k][i] = 0;
                }
            }
        }
    }
}
