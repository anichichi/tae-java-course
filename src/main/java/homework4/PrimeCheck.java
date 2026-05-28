package homework4;

public class PrimeCheck {
    public static void main(String[] args) {
        int MyAge=29;
        boolean isPrime = true;

        if (MyAge< 2) {
            isPrime = false;
        } else {
            for (int i = 2; i <= MyAge / 2; i++) {
                if (MyAge % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(MyAge + " — მარტივია");
        } else {
            System.out.println(MyAge + " — არ არის მარტივი");
        }
    }
    }

