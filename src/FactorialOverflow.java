public class FactorialOverflow {

    // This func takes in an int n, and then using a for loop,
    // multiples result by i in the for loop, until i == n.
    // This results in the returned value being n!
    static int factorialInt(int n){
        int result = 1;
        for (int i = 2; i <= n; i++){
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) throws Exception {
        int first_error = -1;

        System.out.printf("%-4s %-15s %s%n", "n", "n! (int)", "Status");
        System.out.println("-".repeat(40));

        // for loop tests up to !20
        for (int n = 1; n <= 20; n++) {
            int current = factorialInt(n);

            // We can use math to test if the value is correct or overflowed.
            // For every positive integer n, n!/n = (n - 1)!.
            // This means we can plug in our values into this formula to check if
            // current n! is correct.
            if (first_error == -1 
                && n > 1 
                && current / n != factorialInt(n - 1)) {
                first_error = n;
            }

            String status = (first_error != -1) ? "INCORRECT" : "ok";
            System.out.printf("%-4d %-15d %s%n", n, current, status);
        }
        System.out.println();
        System.out.println("Incorrect results begin at: " + first_error + "!");
        System.out.println("Why: " + first_error + "! = 6,227,020,800, which is larger than Integer.MAX_VALUE (" + Integer.MAX_VALUE + ").");
        System.out.println("An int is 32 bits, so the value overflows and silently wraps around (two's complement),");
        System.out.println("giving a wrong (sometimes negative) result with no error or warning.");
    }
}
