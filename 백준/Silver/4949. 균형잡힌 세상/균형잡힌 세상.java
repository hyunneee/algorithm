import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        Stack<Character> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        Boolean isBal = true;
        while(!str.equals(".")){
            stack = new Stack<>();
            isBal = true;
            for(char i : str.toCharArray()){
                if(i == '(' || i == '['){
                    stack.push(i);
                } else if(i == ')'){
                    if(stack.isEmpty() || stack.peek() != '('){
                        isBal = false;
                        break;
                    }
                    stack.pop();
                } else if(i == ']'){
                    if(stack.isEmpty() || stack.peek() != '['){
                        isBal = false;
                        break;
                    }
                    stack.pop();
                }
            }
            if(!isBal || !stack.isEmpty()){
                sb.append("no\n");
            } else {
                sb.append("yes\n");
            }
            str = br.readLine();
        }
        System.out.println(sb.toString());
    }
}