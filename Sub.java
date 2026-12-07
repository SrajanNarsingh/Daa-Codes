import java.util.*;

public class Sub {
    public static void main(String[] args) {
        int d=0;
        int temp=0;
        int temp2=0;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the First Number : ");
        String FirstNum = sc.next();
        int p = FirstNum.length();
        int[] arr1 = new int[p];
        int z=0;

        System.out.print("Enter the Second Number : ");
        String SecondNum = sc.next();
        int q = SecondNum.length();
        int[] arr3 = new int[q];
        int x=0;

        for (int i = 0; i < p; i++) {// fill the 1st arr
            arr1[i] = FirstNum.charAt(i) - '0';
        }

        int a=p;
        if (a!=0){
            while (z<p-1 && arr1[z]==0){
                    z++;
                    a--;
            }
        }

        int[] arr = new int[a];


        for (int i=0;i<a;i++){//first num removing 0
            arr[i]=arr1[i+z];
        }

        int[] AgentK = new int[a];


        for (int i = 0; i < q; i++) {// fill the 2nd arr
            arr3[i] = SecondNum.charAt(i) - '0';
        }

        int b=q;

        if (b!=0){
            while (x<q-1 && arr3[x]==0){
                x++;
                b--;
            }
        }

        int[] arr2 = new int[b];

        for (int i=0;i<b;i++){//helps to remove 0
            arr2[i]=arr3[i+x];
        }

        int[] AgentJ = new int[b];

        if (a==b){
            int c=0;

            while(c<a){
                if(arr[c]!=arr2[c]){
                    break;
                }
                c++;
            }

            if(c==a){
                System.out.println("0");
                return;
            }
        }

        int n = b;

        if (a == b) {
            int[] sub = new int[a];
            int c = 0;
            while (c < a) {// check which arr no is bigger
                if (arr[c] != arr2[c]) {
                    break;
                }
                c++;
            }

            if (arr2[c] > arr[c]) {// when the second no is bigger

                for (int i = n - 1; i >= 0; i--) {

                    if (arr[i] > arr2[i] && arr2[i] == 0) {
                        for (int j = i - 1; j >= 0; j--) {
                            if (arr2[j] != 0) {
                                arr2[j] = arr2[j] - 1;

                                for (int k = j + 1; k < i; k++) {
                                    arr2[k] = arr2[k] + 9;
                                }

                                arr2[i] = arr2[i] + 10;
                                sub[i] = arr2[i] - arr[i];
                                break;
                            }
                        }
                    }

                    else if (i != 0 && arr[i] > arr2[i] && arr2[i - 1] == 0) {
                        for (int j = i - 1; j >= 0; j--) {
                            if (arr2[j] != 0) {
                                arr2[j] = arr2[j] - 1;

                                for (int k = j + 1; k < i; k++) {
                                    arr2[k] = arr2[k] + 9;
                                }

                                arr2[i] = arr2[i] + 10;
                                sub[i] = arr2[i] - arr[i];
                                break;
                            }
                        }
                    }

                    else if (i != 0 && arr[i] > arr2[i] && arr2[i - 1] != 0) {
                        arr2[i] = arr2[i] + 10;
                        arr2[i - 1] = arr2[i - 1] - 1;
                        sub[i] = arr2[i] - arr[i];
                    }

                    else {
                        sub[i] = arr2[i] - arr[i];
                    }
                }
            }

            else if (arr[c] > arr2[c]) {// when the first no is bigger
                for (int i = n - 1; i >= 0; i--) {

                    if (arr2[i] > arr[i] && arr[i] == 0) {
                        for (int j = i - 1; j >= 0; j--) {
                            if (arr[j] != 0) {
                                arr[j] = arr[j] - 1;

                                for (int k = j + 1; k < i; k++) {
                                    arr[k] = arr[k] + 9;
                                }

                                arr[i] = arr[i] + 10;
                                sub[i] = arr[i] - arr2[i];
                                break;
                            }
                        }
                    }

                    else if (i != 0 && arr2[i] > arr[i] && arr[i - 1] == 0) {
                        for (int j = i - 1; j >= 0; j--) {
                            if (arr[j] != 0) {
                                arr[j] = arr[j] - 1;

                                for (int k = j + 1; k < i; k++) {
                                    arr[k] = arr[k] + 9;
                                }

                                arr[i] = arr[i] + 10;
                                sub[i] = arr[i] - arr2[i];
                                break;
                            }
                        }
                    }

                    else if (i != 0 && arr2[i] > arr[i] && arr[i - 1] != 0) {
                        arr[i] = arr[i] + 10;
                        arr[i - 1] = arr[i - 1] - 1;
                        sub[i] = arr[i] - arr2[i];
                    }

                    else {
                        sub[i] = arr[i] - arr2[i];
                    }
                }
            }

            if (arr2[c] > arr[c]) {
                System.out.print("-");
                for (int i = 0; i < n; i++) {
                    System.out.print(sub[i]);
                }
            } else if (arr[c] > arr2[c]) {
                for (int i = 0; i < n; i++) {
                    System.out.print(sub[i]);
                }
            }
        }

        if (a>b){
            for (int i=a-1;i>=0;i--){
                temp=0;
                temp2=0;
                temp = arr[i] % 10;
                if (i>=(a-b)){
                    temp2 = arr2[i-(a-b)] % 10;
                }
                else {
                    temp2=0;
                }
                if (temp<temp2){
                    for (int j=i-1;j>=0;j--){
                        if (arr[j]==0){//question what if someone put a value in FirstNum like "000000001" and in SecondNum like "1000" which will be the bigger one by this code
                            arr[j]=arr[j]+9;
                        }
                        else if (arr[j]!=0){
                            arr[j]=arr[j]-1;
                            arr[i]=arr[i]+10;
                            temp=arr[i];
                            break;
                        }
                    }
                    AgentK[d]=temp-temp2;
                    d++;
                }    
                else {
                    AgentK[d]=temp-temp2;
                    d++;
                }
            }
            for (int i=d-1;i>=0;i--){
                System.out.print(AgentK[i]);
            }
        }
        
        if (a<b){
            for (int i=b-1;i>=0;i--){
                temp=0;
                temp2=0;
                temp = arr2[i] % 10;
                if (i>=(b-a)){
                    temp2 = arr[i-(b-a)] % 10;
                }
                else {
                    temp2=0;
                }
                if (temp<temp2){
                    for (int j=i-1;j>=0;j--){
                        if (arr2[j]==0){
                            arr2[j]=arr2[j]+9;
                        }
                        else if (arr2[j]!=0){
                            arr2[j]=arr2[j]-1;
                            arr2[i]=arr2[i]+10;
                            temp=arr2[i];
                            break;
                        }
                    }
                    AgentJ[d]=temp-temp2;
                    d++;
                }    
                else {
                    AgentJ[d]=temp-temp2;
                    d++;
                }
            }
            System.out.print("-");
            for (int i=d-1;i>=0;i--){
                System.out.print(AgentJ[i]);
            }
        }
        sc.close();
    }
}