import java.util.Scanner;

public class Main {
    static int A = 0;
    static int B = 0;
    public static int f(){
        if(A > B) return 1;
        else if(A < B) return -1;
        else return 0;
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;
        int record = 0;
        for(int i=0;i<n;i++){
            char c = sc.next().charAt(0);
            int s = sc.nextInt();
            if(c == 'A'){
                A += s;
            }
            else if(c == 'B'){
                B += s;
            }
            if(f() != record) cnt++;
            record = f();
        }

        System.out.println(cnt);
    }
}