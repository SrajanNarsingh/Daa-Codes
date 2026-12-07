import java.util.*;
public class factor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int c=0;
        for (int i=1;i<=n;i++){
            if (n%i==0){
                System.out.print(i+" ");
                c++;
            }
        }
        if (c==0){
            System.out.println("It don't have any factor");
        }
    }
}
