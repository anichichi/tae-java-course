package homework4;
/** @author <ანი ჭიჭინაძე> */
public class FizzBuzz {
    public static void main(String[] args) {
    int age = 29; //
    int limit = age * 3;

    for (int i = 1; i <= limit; i++) {
        if (i % 3 == 0 && i % 5 == 0) {
            System.out.println("FizzBuzz");
        } else if (i % 3 == 0) {
            System.out.println("Fizz");
        } else if (i % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println(i);
        }
    }
}

}
