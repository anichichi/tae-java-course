/** @author ანი ჭიჭინაძე */

package homework7;

public class PolymorphismDemo {
    public static void main(String[] args) {
        Animal[] animals = {
                new Dog("Rex"),
                new Cat("Nabi"),
                new Dog("Buddy"),
                new Cat("Luna")
        };

        for (Animal a : animals) {
            if (a instanceof Dog) {
                System.out.print(a.name + " (Dog): ");
            } else {
                System.out.print(a.name + " (Cat): ");
            }
            a.makeSound();
            a.sleep();
        }
    }
}
