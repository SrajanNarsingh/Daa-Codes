import java.util.*;

public class Dublicate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int a = sc.nextInt();

        int[] arr = new int[a];

        for (int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        int[] array = new int[a];

        int d = 0;
        
        int count=0;

        for (int i = 0; i < a; i++) {

            for (int j=0;j<a;j++){
                if (arr[i]==arr[j]){
                     break;
                }
            }
            count++;
        }

        System.out.println(count);

        sc.close();
    }
}


