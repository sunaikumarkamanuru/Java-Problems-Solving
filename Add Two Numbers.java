class Addnumbers
{
    public static void main(String args[])
    {
        int a = 5;
        int b = 4;

        int result = a + b;

        System.out.println(result);
    }
}


// Taking the input from the user

import java.util.Scanner;
class Addnumbers
{
    public static void main(String args[])
    {
        int a, b;

        Scanner sc = new Scanner(System.in);             // Create the Scanner obj

        System.out.println("Enter the number a");
        a = sc.nextInt();                                // Read user input

        System.out.println("Enter the number b");
        b = sc.nextInt();                                // Read user input

        int result = a + b;

        System.out.println(result);
    }
}