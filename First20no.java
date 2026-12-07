public class First20no {
    public static void main(String[] args) {
        long n = 1;
        long count = 0;

        while (count < 20) {
            long sum = 0;
            for (long i = 1; i < n; i++) {
                if (n % i == 0) {
                    sum += i;
                }
            }

            if (sum == n) {
                System.out.println(n);
                count++;
            }
            n++;
        }
    }
}