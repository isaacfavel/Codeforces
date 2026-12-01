import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P_155A {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n=Integer.parseInt(br.readLine().trim());
        StringTokenizer st =new StringTokenizer(br.readLine());
        int k=Integer.parseInt(st.nextToken());
        int mayor=k;
        int menor=k;
        int cont=0;
        for (int i = 0; i < n-1; i++) {
            k=Integer.parseInt(st.nextToken());
            if(mayor <k){
                cont++;
                mayor=k;
            }
            if(menor>k){
                cont++;
                menor=k;
            }
                            
        }
        System.out.println(cont);
    }
}
