/** @author ანი ჭიჭინაძე */
package homework5;

public class Fibonacci {
    public static long fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        long prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println(fib(29));
        System.out.println(fib(10));
        System.out.println(fib(20));
    }

}
