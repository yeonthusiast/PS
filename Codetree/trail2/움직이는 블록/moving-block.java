import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] blocks = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            blocks[i] = sc.nextInt();
            sum += blocks[i];
        }
        // Please write your code here.
        // 각 자리에 총합/n개씩 있어야 함
        // 더 적은 걸 움직이면 안됨. 초과하는 수만큼 이동
        // 각 위치에서 초과하는 수가 총 이동 블럭 수이다.
        int set = sum/n;
        int cnt = 0;
        for(int i=0;i<n;i++){
            if(blocks[i] > set){
                cnt += blocks[i] - set;
            }
        }
        System.out.println(cnt);
    }
}