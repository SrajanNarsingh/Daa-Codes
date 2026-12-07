import java.util.*;
public class Marks{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 

        System.out.print("Enter no of Row :");
        int Row = sc.nextInt();

        System.out.print("Enter no of Column :");
        int Column = sc.nextInt();

        System.out.print("Write the Subject you want to shot from: ");
        int Subject = sc.nextInt();
        Subject -=1;

        int[][] Sheet= new int[Row][Column];

        for (int i = 0; i < Row; i++) {
            for (int j = 0; j < Column; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                Sheet[i][j] = sc.nextInt();
            }
        }

        for (int i=0;i<Row;i++){
            for (int j=i+1;j<Row;j++){
                if (Sheet[i][Subject]<Sheet[j][Subject]){
                    for (int k=0;k<Column;k++){
                        int temp = Sheet[i][k];
                        Sheet[i][k] = Sheet[j][k];
                        Sheet[j][k] = temp;
                    }
                }
            }
        }

        System.out.println("Sorted Sheet With a respect to a Subject "+ Subject+" :");

        for (int i = 0; i < Row; i++) {
            for (int j = 0; j < Column; j++) {
                System.out.print(Sheet[i][j] + " ");
            }
            System.out.println();
        }
    }
}