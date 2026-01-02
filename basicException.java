import java.util.Scanner;

/*
EXCEPTION
An execption is a runtime error.
An execption is an abnormal situation or un-expected situation in a noraml execution flow.
An exception encounter due to dependency, if one part of the program is dependent to another part then there might
be a chance of getting Exception.
AN EXCEPTION ALSO ENCOUNTER DUE TO WRONG INPUT GIVEN BY THE USER.

Note :- As a developer we are responsibe to handle the Exception. System admin is responsibe to handle the error
because we cannot recover from error.

1) java.lang.ArithmeticException
Whenever we divide a number by zero (an int value) then we will get an exception i.e
java.lang.ArithmeticException
Example :
System.out.println(10/0);
2) java.lang.NullPointerException
Whenever we want to call any non static field or non static method and if the reference is holding null then we will
get java.lang.NullPointerException.
Example :
String str = null;
System.out.println(str.length());
3) java.lang.NumberFormatException
Whenever we try to convert a String into integer or any other type and if the number is not in a proper format then
we will get an
Exception java.lang.NumberFormatException
Example :
String str = "NIT"; System.out.println(Integer.parseInt(str));
4) java.lang.ArrayIndexOutOfBoundsException
If we try to access the the index of an array and if the index is
out of the bound then we will get java.lang.ArrayIndexOutOfBoundsException
Example :
int []arr = {10,20,30}; System.out.println(arr[3]);
5) java.lang.NegativeArraySizeException
At the time of declaration we can't pass the sixe of an array in Negative.
Example :
int []arr = new int[-2];
6) java.util.InputMismatchException
At the time of taking the input, if the input is not matching with proper format then we will get
java.util.InputMismatchException
Example :
Scanner sc = new Scanner(System.in); System.out.print("Enter
your Roll numebr :"); int roll = sc.nextInt();
Exception format :
Whenever we print exception object using System.out.println() statement the format of exception is as
follows :
Fully Qualified Name : errorMessage

 ----------------------------------------------------------------------------------------------------------------------
 1) try block
2) catch block
3) finally block (try with resourses 1.7v)
4) throw
5) throws

==>  With try block we can write either catch block or finally block or both. -> In between try and catch we can't write any kind of statement. -> try block will trace our program line by line. -> If we have any exception inside the try block,With the help of JVM, try block will automatically create the
appropriate Exception object and then throw the Exception Object to the nearest catch block. -> In the try block whenever we get an exception the control will directly jump to the nearest catch block so the
remaining code of try block will not be executed. -> catch block is responsible to handle the exception. -> catch block will only execute if there is an exception inside try block.
try block :
==> Whenever our statement is error suspecting statement OR Risky statement then we should write that statement inside
the try block.
==> try block must be followed either by catch block or finally block or both.
==> try block is responsible to trace our code line by line, if any execption encounter then with the help of JVM, TRY
BLOCK WILL CREATE APPROPRIATE EXECPTION OBJECT, AND THROW THIS EXCEPTION OBJECT to the
nearest catch block.
==> After the execption in the try block, the remaining code of try block will not be executed because control will directly transfer to the catch block.
In between try and catch block we cannot write any kind of statement.
 catch block :
The main purpose of catch block to handle the exception which is thrown by try block.
catch block will only executed if there is an exception in the try block.

finally:
finally is a block which is meant for Resource handling purposes.
According to Software Engineering, the resources are memory creation, buffer creation, opening of a database,
working with files, working with network resourses and so on.
Whenever the control will enter inside the try block always the finally block would be executed.
We should write all the closing statements inside the finally block because irrespective of exception finally block
will be executed every time.
If we use the combination of try and finally then only the resources will be handled but not the execption, on the other
hand if we use try-catch and finally then execption and resourses both will be handled.
Limtation of finally

1) In order to close the resourses, user is responsible to write finally block manualy.
2) Due to finally block the length of the program will be increased.
3) In order to close the resourses inside the finally block, we need to define the resourses outside of
try block.
 */
public class basicException {
    public static void main(String[] args) {
        System.out.println("Hello Client!! Welcome to my Application");
        Scanner sc = new Scanner(System.in);
        try
        {
            System.out.print("Enter your Employee Id :");
            int id = sc.nextInt();
            System.out.print("Enter your Employee Name :");
            String name = sc.nextLine();
            name = sc.nextLine();
            System.out.println("Hello "+name+ " your employee id is :"+id);
            System.out.println("You have registered successfully!!!");
        }
        catch(Exception e)
        {
            System.err.println("Please provide only numeric values");
        }
        System.out.println("Thank you for Visiting my application.");
        sc.close();
    }
}