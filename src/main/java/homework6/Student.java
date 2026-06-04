/** @author ანი ჭიჭინაძე */
package homework6;

public class Student {

    String name;
    int[] grades;

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double averageGrade() {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    public String getStatus() {
        if (averageGrade() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("ანი", new int[]{85, 92, 78});
        System.out.println(s1.averageGrade());
        System.out.println(s1.getStatus());

        Student s2 = new Student("ბექა", new int[]{40, 55, 50});
        System.out.println(s2.averageGrade());
        System.out.println(s2.getStatus());
    }
}