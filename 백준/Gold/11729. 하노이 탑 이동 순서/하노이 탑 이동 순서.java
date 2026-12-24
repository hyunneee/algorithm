import java.util.Scanner;

public class Main {
    public static int cnt = 0;
    public static StringBuilder sb; 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sb = new StringBuilder();
        hanoi(1,2,3,n);
        System.out.println(cnt);
        System.out.println(sb.toString());
    }

    public static void hanoi(int a, int b, int c, int n){
        if(n > 1){
            hanoi(a, c, b, n-1);
            cnt++;
            sb.append(a).append(" ").append(c).append("\n");
            hanoi(b, a, c, n-1);
            return ;
        }
        cnt++;
        sb.append(a).append(" ").append(c).append("\n");
        return ;
    }
}
