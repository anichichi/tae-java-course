/** @author ანი ჭიჭინაძე */

package homework5;

public class PasswordChecker {
    public static boolean isStrong(String password) {
        if (password.length() < 8) return false;
        boolean hasDigit = false;
        boolean hasUpper = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) hasDigit = true;
            if (Character.isUpperCase(password.charAt(i))) hasUpper = true;
        }
        return hasDigit && hasUpper;
    }

    public static void main(String[] args) {
        System.out.println(isStrong("Hello123"));
        System.out.println(isStrong("hello"));
        System.out.println(isStrong("HELLO123"));
    }
}
