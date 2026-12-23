import java.io.*;
import java.util.StringTokenizer;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // 식빵 개수
        int n = Integer.parseInt(st.nextToken());
        // 암호문 개수
        int m = Integer.parseInt(st.nextToken());
        // 식빵 내용
        st = new StringTokenizer(br.readLine());
        String s = st.nextToken();
        
        // 식빵을 리스트로 저장
        LinkedList<Character> l = new LinkedList<>();

        for(int i=0;i<n;i++){
            l.add(s.charAt(i));
        }

        ListIterator<Character> it = l.listIterator(l.size());

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            char command = st.nextToken().charAt(0);

            if(command == 'L' && it.hasPrevious()){
                it.previous();
            }
            else if(command == 'R' && it.hasNext()){
                it.next();
            }
            else if(command == 'D' && it.hasNext()){
                it.next();
                it.remove();
            }
            else if(command == 'P'){
                it.add(st.nextToken().charAt(0));
            }

        }

        it = l.listIterator();
        while(it.hasNext()){
            System.out.print(it.next());
        }
    }
}