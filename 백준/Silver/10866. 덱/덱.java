import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int MV = 10005;
        int[] dat = new int[2*MV + 1];
        int head = MV; int tail = MV; int x = 0;
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<N;i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            switch(cmd){
                case "push_front":
                    x = Integer.parseInt(st.nextToken());
                    dat[--head] = x;
                    break;
                case "push_back":
                    x = Integer.parseInt(st.nextToken());
                    dat[tail++] = x;
                    break;
                case "pop_front":
                    if(head == tail){
                        sb.append("-1\n");
                    } else{
                        sb.append(dat[head]).append("\n");
                        head++;
                    }
                    break;
                case "pop_back":
                    if(head == tail){
                        sb.append("-1\n");
                    } else{
                        tail--;
                        sb.append(dat[tail]).append("\n");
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
            }
        }
        System.out.println(sb.toString());
    }
}
