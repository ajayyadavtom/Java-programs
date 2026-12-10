package marks;

import java.util.Scanner;

public class MarksDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read marks as strings
        System.out.print("Enter marks of Subject 1: ");
        String s1 = sc.nextLine();

        System.out.print("Enter marks of Subject 2: ");
        String s2 = sc.nextLine();

        System.out.print("Enter marks of Subject 3: ");
        String s3 = sc.nextLine();

        // Convert String into Integer wrapper objects
        Integer m1 = Integer.valueOf(s1);
        Integer m2 = Integer.valueOf(s2);
        Integer m3 = Integer.valueOf(s3);

        // Unboxing happens automatically
        int total = m1 + m2 + m3;

        // Calculate average
        double average = total / 3.0;

        // Display result
        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);

        sc.close();
    }
}
