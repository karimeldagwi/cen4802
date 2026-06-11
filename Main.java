/**
 * Demonstrates generating and printing the first 10 Fibonacci numbers
 * using a recursive Fibonacci function.
 */
public class Main {

    /**
     * Program entry point.
     * Prints the first 10 Fibonacci numbers separated by spaces.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
    }
// Updated Code
    /**
     * Computes the nth Fibonacci number using recursion.
     *
     * The Fibonacci sequence is defined as:
     * F(0) = 0
     * F(1) = 1
     * F(n) = F(n - 1) + F(n - 2) for n > 1
     *
     * @param n the position in the Fibonacci sequence
     * @return the Fibonacci number at position n
     */
    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }
}