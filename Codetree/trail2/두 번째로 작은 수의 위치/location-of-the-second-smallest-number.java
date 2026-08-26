import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            temp[i] = arr[i];
        }
        Arrays.sort(temp);
        int first = temp[0];
        int val = 0;
        int idx = 0;
        for(int i=1;i<n;i++){
            if(first != temp[i]){
                val = temp[i];
                break;
            }
        }
        if(val == 0) idx = -1;
        else{
            boolean exist = false;
            for(int i=0;i<n;i++){
                if(exist && arr[i] == val){
                    idx = -1;
                    break;
                }
                if(arr[i] == val){
                    idx = i+1;
                    exist = true;
                }
            }
        }
        System.out.println(idx);
    }
}