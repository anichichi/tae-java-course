/** @author ანი ჭიჭინაძე */

package homework7;

public class Bike extends Vehicle {
    public Bike(String brand) {
        super(brand);
    }

    @Override
    public void start() {
        System.out.println(brand + " pedaling...");
    }
}
