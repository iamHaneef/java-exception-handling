package Palindrome_Exception;


import java.util.*;

class PalindromeException extends Exception {

    public PalindromeException(String message) {
        super(message);
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        for (int num : list) {

            try {

                int original = num;
                int reverse = 0;

                while (num > 0) {
                    int digit = num % 10;
                    reverse = reverse * 10 + digit;
                    num = num / 10;
                }

                if (original == reverse) {
                    throw new PalindromeException(
                            "Number is a palindrome"
                    );
                }

                System.out.println(reverse);

            } catch (PalindromeException e) {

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
