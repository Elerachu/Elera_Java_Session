public class sumtoN {
    public static void main(String[] args) {
        int n = 5;
        int sum = 0;

        int i = 1;
        while (i <= n) {
            sum = sum + i;
            i = i+1;
            System.out.println("\n Within the loop, the sum is " + sum);
        }
        System.out.println("\n The sum is " + sum);

    }
}
