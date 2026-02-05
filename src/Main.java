public class Main {
    public static void main(String... args) {

        for (int i =100; i < 10000; i++) {
            int sum = 0;
            int temp = i;
            int n = String.valueOf(i).length();

            while (temp > 0){
                int digit = temp % 10;
                sum += Math.pow(digit, n);
                temp /=10;

            }

            if (sum == i){
                System.out.println(i);
            }

        }
    }
}
