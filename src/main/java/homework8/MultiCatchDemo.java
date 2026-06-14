/** @author ანი ჭიჭინაძე */
package homework8;

public class MultiCatchDemo {

    public static void processInput(String input) {
        try {
            int result = Integer.parseInt(input);
            int[] arr = {10, 20};
            System.out.println(arr[result] / result);
        } catch (NumberFormatException e) {
            System.out.println("რიცხვი არ არის: " + input);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ინდექსი არ არსებობს: " + input);
        } catch (ArithmeticException e) {
            System.out.println("ნულზე გაყოფა: " + input);
        }
    }

    public static void main(String[] args) {
        processInput("abc");
        processInput("0");
        processInput("99");
    }
}