package homework4;

public class SumOfDigits {

    public static void main(String[] args) {
        int BirthYear=1996;
        int sum=0;
        while (BirthYear > 0) {
            sum += BirthYear % 10;
            BirthYear /= 10;
        }

        System.out.println("ციფრების ჯამი: " + sum);
    }
    }

