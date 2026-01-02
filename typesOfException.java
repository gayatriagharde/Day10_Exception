import java.util.InputMismatchException;
import java.util.Scanner;

/*
Checked Exception :
In java some exceptions are very common exceptions are called Checked excption here compiler takes very much care
and wanted the clarity regarding the exception by saying that, by using this code you may face some problem at
runtime and you did not report me how would you handle this situation at runtime are called Checked exception, so
provide either try-catch or declare the method as throws.
All the checked exceptions are directly sub class of java.lang.Exception Eg:
---
FileNotFoundException, IOException, InterruptedException,ClassNotFoundException, SQLException,
CloneNotSupportedException, EOFException and so on

Unchecked Exception :-
The exceptions which are rarely occurred in java and for these kinds of exception compiler does not take any
care are called unchecked exception.
Unchecked exceptions are directly entertain by JVM because they are rarely occurred in java.
All the un-checked exceptions are sub class of RuntimeException RuntimeException is also
Unchecked Exception.
Eg: ---
ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException, NumberFormatException,
ClassCastException, ArrayStoreException and so on.

Some Bullet points regarding Checked and Unchecked :
Checked Exception :
1) Common Exception
2) Compiler takes care (Will not compile the code)

3) Handling is compulsory (try-catch OR throws)
4) Directly the sub class of java.lang.Exception
Unchecked Exception :
1) Rare Exception
2) Comiler will not take any care
3) Handling is not Compulsory
4) Sub class of RuntimeException


*Why compiler takes very much care regarding the checked Exception ?
As we know Checked Exceptions are very common exception so in case of checked exception "handling is  compulsory" because checked Exception depends upon other resources as shown below.
IOException (we are depending upon System Keyboard OR Files ) FileNotFoundException(We
are depending upon the file) InterruptedException (Thread related problem)
ClassNotFoundException (class related problem)
SQLException (SQL related or database related problem)
CloneNotSupportedException (Object is the resourse) EOFException(We are
depending upon the file)
 */
public class typesOfException {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (sc) {
            System.out.print("Enter your Roll number :");
            int roll = sc.nextInt();
            System.out.println("Your Roll is :" + roll);
        } catch (InputMismatchException e) {
            System.err.println("Provide Valid input!!");
            try {
                System.out.println(10 / 0);
            } catch (ArithmeticException e1) {
                System.err.println("Divide by zero problem");
            }
        } finally {

            try {
                throw new ArrayIndexOutOfBoundsException("Array is out  of bounds ");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.err.println("Array is out of Bounds");
            }
        }
    }
}
