import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int MAX_VALUE = 10001;
        int[] stack = new int[MAX_VALUE];
        int pos = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<N;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            switch(st.nextToken()){
                case "push":
                    int val = Integer.parseInt(st.nextToken());
                    stack[pos++] = val;
                    break;
                case "pop":
                    if(pos > 0) {
                        sb.append(stack[pos-1]).append("\n");
                        pos--;
                    } else {
                        sb.append("-1\n");
                    }
                    break;
                case "size":
                    sb.append(pos).append("\n");
                    break;
                case "empty":
                    if(pos > 0) sb.append("0\n");
                    else sb.append("1\n");
                    break;
                case "top":
                    if(pos > 0) sb.append(stack[pos-1]).append("\n");
                    else sb.append("-1\n");
                    break;
                default:
                    break;
            }
        }
        System.out.println(sb.toString());
    }
}
