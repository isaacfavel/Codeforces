import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int t = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < t; i++) {
            long ano = Long.parseLong(br.readLine());
            
            if (ano % 400 == 0) {
                sb.append("Alicia pro\n");
            } else if (ano % 100 == 0) {
                sb.append("Alicia zzz\n");
            } else if (ano % 4 == 0) {
                sb.append("Alicia pro\n");
            } else {
                sb.append("Alicia zzz\n");
            }
        }
        
        System.out.print(sb);
    }
}