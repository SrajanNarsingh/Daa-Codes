import java.util.*;

public class substraction {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Write the length of array ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] arr2 = new int[n];
        int[] sub = new int[n];

        System.out.println("Write Elements of arr ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Write Elements of arr2 ");
        for (int i = 0; i < n; i++) {
            arr2[i] = sc.nextInt();
        }

        int z = 0;
        while (z < n) { // check if the array is not same
            if (arr[z] != arr2[z]) {
                break;
            } else {
                z++;
            }
        }

        if (z < n && arr2[z] > arr[z]) {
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

        else if (z < n && arr[z] > arr2[z]) {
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

        else if (z == n) {
            for (int i = 0; i < n; i++) {
                sub[i] = 0;
            }
        }

        if (arr2[z] > arr[z]) {
            for (int i = 0; i < n; i++) {
                System.out.print(sub[i]);
            }
        } else if (arr[z] > arr2[z]) {
            System.out.print("-");
            for (int i = 0; i < n; i++) {
                System.out.print(sub[i]);
            }
        }

        sc.close();
    }
}

// ctrl+z mistake