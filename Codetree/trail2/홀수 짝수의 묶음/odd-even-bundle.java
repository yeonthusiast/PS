import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] numbers = new int[N];
        for (int i = 0; i < N; i++) {
            numbers[i] = sc.nextInt();
        }
        // Please write your code here.
        // 짝 1개, 홀 6개 -> 짝, 홀, 홀+홀, 홀, 홀+홀

        // 짝 개수와 홀 개수를 셈
        // 개수가 같으면 더한 게 답
        // 홀 1개, 짝 6개 -> 짝, 홀, 짝+짝...
        // 홀 2개, 짝 6개 -> 짝, 홀, 짝, 홀, 
        // 홀이 많으면: 홀+홀=짝으로 만들기. 홀수를 짝수개로 묶음
        // 짝이 많으면: 홀+짝=홀로 만들기
        // 동일한 개수만큼은 그냥 더하고, 남는 건 따로 처리
        int even = 0;
        int odd = 0;
        for(int i=0;i<N;i++){
            if(numbers[i]%2==0) even++;
            else odd++;
        }
        int set = Math.min(even, odd);
        even -= set;
        odd -= set;
        set *= 2;
        if(even > 0){
            set++;
        }
        else if(odd > 0){
            // 홀+홀, 홀 -> 홀 3개로 세트 2개
            while(odd >= 3){
                odd -= 3;
                set += 2;
            }

            // 홀이 홀수개이면 3개가 한 세트임
            if(odd == 1){
                set--;
            }
            else if(odd == 2){
                set++;
            }
        }
        System.out.println(set);
    }
}