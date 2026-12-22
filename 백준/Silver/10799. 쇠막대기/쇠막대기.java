import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        Stack<Character> stack = new Stack<>();
        int val = 0;
        char[] arr = str.toCharArray();
        for(int i=0;i<arr.length;i++){
            char c = arr[i];
            if(c == '('){
                stack.push('(');
            } else if(c == ')'){
                stack.pop();
                if(arr[i-1] == ')'){
                    val++;
                } else{
                    val += stack.size();
                }
            }
        }
        System.out.println(val);
    }
}
