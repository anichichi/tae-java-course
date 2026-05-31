package homework5;
/** @author ანი ჭიჭინაძე */
public class DigitCounter {

    public static int countDigits(int n) {

        if (n == 0) return 1;
        n = Math.abs(n);
        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countDigits(1996));
        System.out.println(countDigits(-42));
        System.out.println(countDigits(0));

    }

}
