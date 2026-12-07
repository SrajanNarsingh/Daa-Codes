import java.util.*;
public class square {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double n=sc.nextDouble();
        double c=n/2;
        for (int i=0;i<=n;i++){
            if ((i*i==n)){
                c=i;
                break;
            }
        }
        double lastlastnum;
        double lastnum;
        double d;
        for (int i=0;i<n;i++){
            lastnum=c;
            c=(c+n/c)/2;
            lastlastnum=c;
            d=lastnum-lastlastnum;
            if (d<0){d*=-1;}
            if (d<0.0000001){break;}
        }
        System.out.println(c);
        sc.close();
    }
}
