import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class P_443A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s=br.readLine();
        StringBuilder sb= new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char car=s.charAt(i);
            if(car >= 97 && car <= 122){
                if (sb.indexOf(String.valueOf(car)) == -1) {
                    sb.append(car);
                }
            }

            
        }
        System.out.println(sb.length());
    }
}
