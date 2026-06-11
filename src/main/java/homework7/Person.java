/** @author ანი ჭიჭინაძე */

package homework7;

import java.util.Arrays;

    public class Person implements Comparable<Person> {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Person other) {
            return Integer.compare(this.age, other.age);
        }

        public void print() {
            System.out.println(name + " (" + age + ")");
        }

        public static void main(String[] args) {
            Person[] people = {
                    new Person("ანი", 29),
                    new Person("გიორგი", 22),
                    new Person("ნინო", 35),
                    new Person("ბექა", 25)
            };

            Arrays.sort(people);

            for (Person p : people) {
                p.print();
            }
        }
    }



