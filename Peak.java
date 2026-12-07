import java.util.*;
public class Peak {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        System.out.print("Write the length of array: ");
        int a=sc.nextInt();

        int[] arr=new int[a];

        for (int i=0;i<a;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Peak no are :");
        for (int i=1;i<a-1;i++){
            if (arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                System.out.println(arr[i]);
            }
        }
    }
}
