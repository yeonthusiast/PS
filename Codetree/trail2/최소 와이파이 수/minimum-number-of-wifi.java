import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n];
        boolean[] wifi = new boolean[n];
        for(int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        int cnt = 0;
        // 앞에서부터 최대한 오른쪽에 두기

        int idx = 0;
        while(idx < n){
            if(arr[idx] == 1){
                cnt++;
                idx += (2*m)+1;
                continue;
            }
            idx++;
        }
        System.out.println(cnt);
    }
}