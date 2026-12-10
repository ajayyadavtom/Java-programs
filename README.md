# Java Programs

Java lab programs for **Object Oriented Programming with Java (1BCS302)**, III Semester
(VTU, Belagavi), Department of CSE, East West College of Engineering, Bengaluru.
All 10 lab experiments from the lab manual, one folder per program, written as standalone
Java files. Every program below was compiled with **JDK 21** and run successfully.

## List of programs

| No. | Program | File | Package |
|-----|---------|------|---------|
| 1 | Add two matrices of order N | `Program-01-Matrix-Addition/MatrixAddition.java` | _(default)_ |
| 2 | Stack class holding 10 integers | `Program-02-Stack/stack/StackDemo.java` | `stack` |
| 3 | Student class with N objects | `Program-03-Student-Details/Details/StudentDemo.java` | `Details` |
| 4 | Shape / Circle / Triangle / Square (polymorphism) | `Program-04-Shape-Polymorphism/shape/ShapeDemo.java` | `shape` |
| 5 | Resizable interface + Rectangle | `Program-05-Resizable-Interface/resize/Main.java` | `resize` |
| 6 | Package `mypack` and its use | `Program-06-Package/mypack/Message.java`, `Program-06-Package/test/Main.java` | `mypack`, `test` |
| 7 | Custom exception for division by zero | `Program-07-Custom-Exception/exception/DivisionDemo.java` | `exception` |
| 8 | Thread class using `super` and `start()` | `Program-08-Thread/thread/ThreadDemo.java` | `thread` |
| 9 | `Department` enum with `valueOf()` | `Program-09-Enum-Department/enumeration/DepartmentDemo.java` | `enumeration` |
| 10 | Wrapper classes, autoboxing / unboxing | `Program-10-Wrapper-Marks/marks/MarksDemo.java` | `marks` |

## How to compile and run

Compile everything at once from the repository root:

```bash
mkdir -p build
javac -d build $(find . -name "*.java")
```

Then run any program with its fully qualified class name (no prefix needed for Program 1,
which uses the default package):

```bash
java -cp build MatrixAddition                # Program 1
java -cp build stack.StackDemo               # Program 2
java -cp build Details.StudentDemo           # Program 3
java -cp build shape.ShapeDemo               # Program 4
java -cp build resize.Main                   # Program 5
java -cp build test.Main                     # Program 6
java -cp build exception.DivisionDemo        # Program 7
java -cp build thread.ThreadDemo             # Program 8
java -cp build enumeration.DepartmentDemo    # Program 9
java -cp build marks.MarksDemo               # Program 10
```

`./run.sh <1-10>` does both steps for a single program.

---

## Program 1 – Matrix addition

**Problem:** Develop a Java program to add TWO matrices of suitable order N.

A square matrix order N is read from the keyboard, the elements of Matrix A and Matrix B are
read, corresponding elements are added, and the sum matrix is printed row by row.

Sample run (N = 2):

```
Enter the size of the square matrix (N): 2
Enter elements for Matrix A:
5 8 2 3
Enter elements for Matrix B:
1 2 3 4
The Sum Matrix is:
6 10
5 7
```

## Program 2 – Stack class

**Problem:** Develop a stack class to hold a maximum of 10 integers with suitable methods, and a
main method to illustrate stack operations.

`Stack` keeps an `int a[] = new int[10]` with `top = -1` and provides `push()`, `pop()`,
`peek()`, `isStackFull()`, `isStackEmpty()` and `display()`. Stack follows LIFO.

Sample run (10 elements pushed):

```
Enter number of elements: 10
Enter the elements:
1 2 3 4 5 6 7 8 9 10
Stack:
10 9 8 7 6 5 4 3 2 1
Top element: 10
Is Stack Full? true
Is Stack Empty? false
Popped element: 10
Stack after pop:
9 8 7 6 5 4 3 2 1
```

## Program 3 – Student class

**Problem:** Create a class `Student` with USN, Name, Branch and Phone variables. Create N
`Student` objects and print their details with suitable headings.

`Student.getDetails(Scanner)` reads the four fields and `displayDetails()` prints them
tab-separated under a heading row.

```
Enter number of students: 3
...
----- Student Details -----
USN	Name	Branch	Phone
101	rahul	CSE	12345
102	seema	ECE	23456
103	suhas	EEE	67891
```

## Program 4 – Shape polymorphism

**Problem:** Create a class `Shape` with subclasses `Circle`, `Triangle` and `Square`, each with
`draw()` and `erase()`. Demonstrate polymorphism.

| Class | Member data |
|-------|-------------|
| Shape | `color` |
| Circle | `radius` |
| Triangle | `base`, `height` |
| Square | `side` |

The same `Shape shape` reference points at different objects and the right overridden
`draw()` / `erase()` runs — runtime polymorphism (method overriding).

```
Drawing Circle
Radius: 5.0
Erasing Circle
Drawing Triangle
Base: 10
Height: 8
Erasing Triangle
Drawing Square
Side: 6
Erasing Square
```

## Program 5 – Resizable interface

**Problem:** Create an interface `Resizable` with `resizeWidth(int width)` and
`resizeHeight(int height)`. Create class `Rectangle` implementing it.

```
Original Rectangle:
Width: 10
Height: 20

After Resizing:
Width: 30
Height: 40
```

## Program 6 – Package `mypack`

**Problem:** Create a package named `mypack`, import and use it in a suitable class.

`mypack/Message.java` holds `public class Message` with `display()`;
`test/Main.java` imports `mypack.Message` and calls it.

```
Hello from mypack package!
```

## Program 7 – Custom exception

**Problem:** Raise a user-defined exception for division by zero using `try`, `catch`, `throw`
and `finally`.

`DivisionByZeroException extends Exception`. `throw` raises it when the divisor is 0, `catch`
handles it, and `finally` always runs.

```
Exception: Cannot divide by zero
Finally block executed
```

## Program 8 – Thread with `super`

**Problem:** Create `MyThread` with a constructor calling the base class constructor via `super`
and starting the thread, so the `run()` method runs concurrently with `main`.

`MyThread extends Thread`, `super(name)` sets the thread name, and both loops print with a
500 ms sleep — so the two threads interleave:

```
Child Thread: 1
Main Thread: 1
Main Thread: 2
Child Thread: 2
Child Thread: 3
Main Thread: 3
Child Thread: 4
Main Thread: 4
Main Thread: 5
Child Thread: 5
```

## Program 9 – Department enum

**Problem:** Use an enumeration `Department` with CSE, ISE, ECE and MECH. Accept a department
name and display it using `valueOf()`.

`valueOf(name.toUpperCase())` converts the string to the enum constant; an invalid name throws
`IllegalArgumentException`, handled by the `catch` block.

```
Enter department name: cSe
Selected Department: CSE
```

```
Enter department name: AG
Invalid department name.
```

## Program 10 – Wrapper classes and autoboxing

**Problem:** Read marks of three subjects as strings, convert them to wrapper objects, and
calculate total and average using autoboxing/unboxing.

`Integer.valueOf()` creates the wrappers and `int total = m1 + m2 + m3` unboxes them.

```
Enter marks of Subject 1: 45
Enter marks of Subject 2: 46
Enter marks of Subject 3: 48
Total Marks = 139
Average Marks = 46.333333333333336
```

---

**Note:** Experiment 11 of the manual is a micro project (team project + report), so it has no
program file here.
