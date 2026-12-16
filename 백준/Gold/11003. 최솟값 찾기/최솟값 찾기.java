import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        ArrayDeque<int[]> deq = new ArrayDeque<>();
        int value = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=1;i<=N;i++){
            value = Integer.parseInt(st.nextToken());
             while(!deq.isEmpty() && deq.getFirst()[0] < i-L+1){
                deq.pollFirst();
            } // 구간 벗어난 값 지우기 
            while(!deq.isEmpty() && deq.peekLast()[1] > value){
                deq.pollLast();
            }
            deq.add(new int[]{i, value});
            sb.append(deq.getFirst()[1]).append(" ");
        }
        System.out.println(sb.toString());

    }
}
