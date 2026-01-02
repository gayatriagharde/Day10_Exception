/*
throw [THROWING THE EXCEPTION OBJCET EXPLICITLY.]
We should use throw keyword to throw the exception object explicitly, In case of try block, try block is responsible to
create the exception object as well as throw the exception object to the nearest catch block
but if we want to throw exception object explicitly then we use throw keyword.
throw new ArithmeticException();
throw new LowBalanceException();
after using throw keyword the control will transfer to the nearest catch block so after throw keyword statement, the
remaining statements are un-reachable.
throws :-
In case of checked Exception if a user is not interested to handle the exception and wants to throw the exception to
JVM, wants to skip from the current situation then we should declare the method as throws.
It is mainly used to work with Checked Exception.

Types of exception in java :
Exception can be divided into two types :
1) Predefined Exception OR Built-in Exception
2) Userdefined Exception OR Custom Exception Predefined

Exception :-
The Exceptions which are already defined by Java software people for some specific purposes are called
predefined Exception or Built-in exception.
 Ex :
IOException, ArithmeticException and so on
Userdefined Exception :-
The exceptions which are defined by user according to their own use and requirement are called User
defined Exception.
Ex:-
InvalidAgeException, GreaterMarksException

How to develop User-defined Exceptions :
As a developer we can develop user-defined checked and user-defined unchecked exception.
If we want to develop checked exception then our user-defined class must extends from java.lang.Exception, on the
other hand if we want to develop un-checked exception then our user-defined class must extends from
java.lang.RuntimeException.
In the user-defined exception class we should write No argument constructor(in case if we don't want to pass any error
message) and we should write parameterized constructor with String errorMessage as a parameter (in case if we want to
pass any error message) with super keyword.
In order to throw the exception object explicitly we should use throw
keyword as well as our user-defined class object must be of Throwable type.
=========================================================================================
Exception propagation :
==> Whenever we call a method and if the the caller method contains any kind of exception and if caller method doesn't
contain any kind of exception handling mechanism (try-catch) then JVM will propagate the exception to caller method
for handling purpose. This is called Exception Propagation.

==> If the caller method also does not contain any exception handling mechanism then JVM will terminate the method from
the stack frame hence the remaining part of the method(m1 method) will not be executed even if we handle the
exception in another caller method like main.
==> If any of the the caller method does not contain any exception handling mechanism then exception will be
handled by JVM, JVM has default exception handler which will provide the exception message and terminates
the program abnormally.
 */

import java.util.Scanner;

@SuppressWarnings("serial")
class InvalidAgeException extends Exception
{
    public InvalidAgeException()
    {
    }
    public InvalidAgeException(String errorMessage)
    {
        super(errorMessage);
    }
}

public class diffthrow_throws {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try(sc)
        {
            System.out.print("Enter your Age :");
            int age = sc.nextInt();
            if(age < 18)
            {
                throw new InvalidAgeException("Age is Invalid");
            }
            else
            {  System.out.println("Welcome to voting Application");
            }

        }
        catch(InvalidAgeException e)
        {
            System.err.println(e);
        }
        System.out.println("Main method completed");
    }
}
