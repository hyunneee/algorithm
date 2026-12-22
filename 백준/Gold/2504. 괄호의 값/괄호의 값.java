import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] arr = br.readLine().toCharArray();
        Stack<Character> stack = new Stack<>();
        int sum = 0; int num = 1;
        for(int i=0;i<arr.length;i++){
            char c = arr[i];
            if(c == '('){
                num *= 2;
                stack.push(c);
            } else if(c == '['){
                num *= 3;
                stack.push(c);
            } else if(c == ')'){
                if(stack.isEmpty() || stack.peek() != '('){
                    sum = 0;
                    break;
                }
                if(arr[i-1] == '(') sum += num;
                num /= 2;
                stack.pop();
            } else if(c == ']'){
                if(stack.isEmpty() || stack.peek() != '['){
                    sum = 0;
                    break;
                }
                if(arr[i-1] == '[') sum += num;
                num /= 3;
                stack.pop();
                }
        }
        if(!stack.isEmpty()){
            sum = 0;
        }
        System.out.println(sum);
    }
}
