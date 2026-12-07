import java.util.*;

public class mirror {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("What is the Lengthe of Your Array : ");
        int a = sc.nextInt();
        System.out.print("What is the no k You Want to Choose : ");
        int k = sc.nextInt();
        int count = 0;

        System.out.print("Enter the Elements of Your Array : ");
        int[] array = new int[a];

        for (int i = 0; i < a; i++) {
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < a - 1; i++) {
            for (int j = i + 1; j < a; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }

        for (int i = 1; i < a - 1; i++) {
            int z = 0;
            int q = 0;
            for (int j = 0; j < a; j++) {
                if (array[i] - k == array[j]) {
                    q++;
                }
                if (array[i] + k == array[j]) {
                    z++;
                }
            }
            if (q != 0 && z != 0) {
                count++;
            }
        }
        if (count == 0) {
            System.out.println("It is Not a Mirror Element");
        } else {
            System.out.println("It is a Mirror Element of " + count + " Numbers");
        }
    }
}