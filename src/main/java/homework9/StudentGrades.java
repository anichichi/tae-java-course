package homework9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentGrades {

    static HashMap<String, List<Integer>> grades = new HashMap<>();

    static double averageFor(String name) {
        List<Integer> studentGrades = grades.get(name);
        int sum = 0;
        for (int grade : studentGrades) {
            sum += grade;
        }
        return (double) sum / studentGrades.size();
    }

    public static void main(String[] args) {
        grades.put("Anna", new ArrayList<>(List.of(85, 92, 78, 90)));
        grades.put("Beka", new ArrayList<>(List.of(70, 65, 80, 75)));
        grades.put("Cika", new ArrayList<>(List.of(95, 98, 92, 100)));

        for (String name : grades.keySet()) {
            System.out.printf("%s: %s avg=%.2f%n", name, grades.get(name), averageFor(name));
        }
    }
}