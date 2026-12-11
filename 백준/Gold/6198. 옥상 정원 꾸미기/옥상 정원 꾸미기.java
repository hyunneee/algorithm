import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Stack<Integer> stack = new Stack<>();
        long cnt = 0L;
        for(int i=0;i<N;i++){
            int tmp = Integer.parseInt(br.readLine());
            while(!stack.isEmpty() && tmp >= stack.peek()){
                stack.pop();
            }
            cnt += stack.size();
            stack.push(tmp);
        }
        System.out.println(cnt);
    }
}
