/** @author ანი ჭიჭინაძე */

package homework7;

    public class Star implements Drawable {
        @Override
        public void draw() {
            System.out.println("Drawing Star ★");
        }

        public static void main(String[] args) {
            Drawable[] figures = {
                    new Square(),
                    new Triangle(),
                    new Star()
            };

            for (Drawable d : figures) {
                d.draw();
            }
        }
}
