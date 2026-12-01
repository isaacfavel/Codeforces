import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        String[] palabras = br.readLine().split(" ");

        boolean[] omi = new boolean[palabras.length];
        for (int i = 0; i < n; i++) {
            int pos = Integer.parseInt(st.nextToken()) - 1;
            omi[pos] = true;
        }

        boolean primero = true;
        for (int i = 0; i < palabras.length; i++) {
            if (!omi[i]) {
                if (!primero) {
                    sb.append(" ");
                }
                sb.append(palabras[i]);
                primero = false;
            }
        }

        System.out.println(sb);
    }
}