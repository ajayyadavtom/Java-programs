package exception;

// throw  -> explicitly raises the custom exception when the divisor is 0.
// try    -> contains the code that may generate the exception.
// catch  -> catches and handles DivisionByZeroException.
// finally-> executes whether an exception occurs or not.
// DivisionByZeroException -> the user-defined exception class extending Exception.

class DivisionByZeroException extends Exception {

    private static final long serialVersionUID = 1L;

    DivisionByZeroException(String message) {
        super(message);
    }
}

public class DivisionDemo {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            if (b == 0) {
                throw new DivisionByZeroException("Cannot divide by zero");
            }
            int result = a / b;
            System.out.println("Result = " + result);
        } catch (DivisionByZeroException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
