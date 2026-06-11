/** @author ანი ჭიჭინაძე */
package homework8;

public class InputValidator {

    public static int processAge(String input)
            throws NumberFormatException, IllegalArgumentException {
        int age = Integer.parseInt(input);
        if (age < 0) {
            throw new IllegalArgumentException("ასაკი უარყოფითია: " + age);
        }
        return age * 12;
    }

    public static void main(String[] args) {
        try {
            System.out.println(processAge("25"));
            System.out.println(processAge("abc"));
        } catch (NumberFormatException e) {
            System.out.println("რიცხვი არ არის: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("არასწორი ასაკი: " + e.getMessage());
        }

        try {
            System.out.println(processAge("-5"));
        } catch (NumberFormatException e) {
            System.out.println("რიცხვი არ არის: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("არასწორი ასაკი: " + e.getMessage());
        }
    }
}