import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        int[] dat = new int[10001];
        int head = 0; int tail = 0;
        for(int i=0;i<N;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            switch(st.nextToken()){
                case "push":
                    int x = Integer.parseInt(st.nextToken());
                    dat[tail++] = x;
                    break;
                case "pop":
                    if(head == tail){
                        sb.append("-1\n");
                    } else{
                        sb.append(dat[head]).append("\n");
                        head++;
                    }
                    break;
                case "size":
                    sb.append(tail-head).append("\n");
                    break;
                case "empty":
                    if(head == tail){
                        sb.append("1\n");
                    } else{
                        sb.append("0\n");
                    }
                    break;
                case "front":
                    if(head == tail){
                        sb.append("-1\n");
                    } else{
                        sb.append(dat[head]).append("\n");
                    }
                    break;
                case "back":
                    if(head == tail){
                        sb.append("-1\n");
                    } else{
                        sb.append(dat[tail-1]).append("\n");
                    }
                    break;
                default:
                    break;
            }
        }
        System.out.println(sb.toString());
    }
}
