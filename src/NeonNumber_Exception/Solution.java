package NeonNumber_Exception;


import java.util.*;

class NotNeonException extends Exception {
    public NotNeonException(String message) {
        super(message);
    }
}

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(sc.nextInt());
        }

        for (int n : list) {

            try {

                int square = n * n;
                int sum = 0;

                while (square > 0) {
                    sum += square % 10;
                    square /= 10;
                }

                if (sum == n) {
                    System.out.println(n);
                } else {
                    throw new NotNeonException(
                            n + " is not a neon number"
                    );
                }

            } catch (NotNeonException e) {

                System.out.println(
                        e.getClass().getSimpleName()
                                + ": "
                                + e.getMessage()
                );
            }
        }

        sc.close();
    }
}
