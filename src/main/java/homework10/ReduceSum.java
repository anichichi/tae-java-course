/** @author Ani Chichinadze */
package homework10;

import java.util.List;

public class ReduceSum {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5);

        // ჯამი
        int sum = nums.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        // ნამრავლი
        int product = nums.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);

        // მაქსიმუმი
        int max = nums.stream().reduce(Integer::max).get();
        System.out.println("Max: " + max);
    }
}