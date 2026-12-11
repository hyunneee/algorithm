import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());   
        StringTokenizer st = new StringTokenizer(br.readLine());
        Stack<Integer> stack = new Stack<>();
        int[] arr = new int[N+1];
        int[] result = new int[N+1]; 

        for(int i=1;i<=N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        } // 입력받기 

        StringBuilder sb = new StringBuilder();
        for(int i=1;i<=N;i++){
            while(stack.size() > 0 && arr[i] > arr[stack.peek()]){
                stack.pop();
            } 
            if(stack.isEmpty()){
                stack.push(i);
                continue;
            }
            result[i] = stack.peek();
            stack.push(i);
        }
        for(int i=1;i<=N;i++){
            sb.append(result[i]).append(" ");
        }
        System.out.println(sb.toString());
    }
}
