import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        ArrayList<Integer> A = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            String s = sc.next();
            if(s.equals("push_back")){
                A.add(sc.nextInt());
            }
            else if(s.equals("pop_back")){
                A.remove(A.size()-1);
            }
            else if(s.equals("get")){
                System.out.println(A.get(sc.nextInt()-1));
            }
            else if(s.equals("size")){
                System.out.println(A.size());
            }
        }
    }
}