import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        ArrayDeque<Integer> q = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<N;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            if(cmd.equals("push")){
                int X = Integer.parseInt(st.nextToken());
                q.add(X);
            } else if(cmd.equals("pop")){
                if(q.isEmpty()){
                    sb.append("-1\n");
                } else{
                    sb.append(q.poll()).append("\n");
                }
            } else if(cmd.equals("size")){
                sb.append(q.size()).append("\n");
            } else if(cmd.equals("empty")){
                if(q.isEmpty()){
                    sb.append("1\n");
                } else{
                    sb.append("0\n");
                }
            } else if(cmd.equals("front")){
                if(q.isEmpty()){
                    sb.append("-1\n");
                } else{
                    sb.append(q.peek()).append("\n");
                }
            } else if(cmd.equals("back")){
                if(q.isEmpty()){
                    sb.append("-1\n");
                } else{
                    sb.append(q.peekLast()).append("\n");
                }
            }
        }
        System.out.println(sb.toString());
    }
}
