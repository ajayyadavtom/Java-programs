package enumeration;

import java.util.Scanner;

// An enum is a user-defined data type that contains a fixed set of named constants.
// valueOf() converts the entered string into the corresponding enum constant.
// toUpperCase() is used so that input like cse or ece also works.
// If the user enters something other than CSE, ISE, ECE or MECH, valueOf()
// throws an IllegalArgumentException, which is handled by the catch block.

enum Department {
    CSE, ISE, ECE, MECH
}

public class DepartmentDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter department name: ");
        String name = sc.nextLine();

        try {
            Department dept = Department.valueOf(name.toUpperCase());
            System.out.println("Selected Department: " + dept);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid department name.");
        }

        sc.close();
    }
}
