import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.
        // 절댓값 큰& 양수 3개 또는 음수 2개+양수 1개
        // 숫자 큰 순 정렬했을 때, 둘을 비교해서 더 큰걸로 결정
        Arrays.sort(arr);
        int plus = arr[n-1]*arr[n-2]*arr[n-3];
        int minus = arr[0]*arr[1]*arr[n-1];
        if(plus > minus){
            System.out.println(plus);
        }
        else{
            System.out.println(minus);
        }
    }
}