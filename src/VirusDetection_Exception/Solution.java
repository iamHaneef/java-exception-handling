package VirusDetection_Exception;


import java.util.*;

class VirusException extends Exception {

    public VirusException(String message) {
        super(message);
    }
}

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<String> list = new ArrayList<>();

        // Read input
        for (int i = 0; i < n; i++) {

            String s = sc.next();

            list.add(s);
        }

        // Process collection
        for (String s : list) {

            try {

                if (s.equalsIgnoreCase("Malware") ||
                        s.equalsIgnoreCase("Trojan")) {

                    throw new VirusException("Virus Detected");
                }

                System.out.println(s);

            } catch (VirusException e) {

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
