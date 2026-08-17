public class BunnyEars {
    static int bunnyEars (int n) {
        if (n == 0) return 0; // base case
        int ears = (n % 2 == 1) ? 2 : 3; // odd -> 2, even -> 3
        return ears + bunnyEars (n - 1); // this bunny + the rest
    }
    public static void main (String [] args) {
        System.out.println(bunnyEars(4));
    }
}
