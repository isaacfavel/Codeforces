import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int minimo = (2 * k) / 3;

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            String nombre = st.nextToken();
            int p = Integer.parseInt(st.nextToken());
            if (p < minimo) {
                System.out.println("Ponte a programar " + nombre);
            }
        }
    }
}