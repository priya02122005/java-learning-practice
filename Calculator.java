import java.util.Scanner;

public class Calculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.println();
            System.out.println("----- CALCULATOR -----");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            if (choice == 6)
            {
                System.out.println("Thank you for using Calculator!");
                break;
            }

            System.out.println("Enter first number:");
            int fnum = sc.nextInt();

            System.out.println("Enter second number:");
            int secnum = sc.nextInt();

            int result = 0;

            switch (choice)
            {
                case 1:
                    result = fnum + secnum;
                    break;

                case 2:
                    result = fnum - secnum;
                    break;

                case 3:
                    result = fnum * secnum;
                    break;

                case 4:
                    if (secnum == 0)
                    {
                        System.out.println("Cannot divide by zero");
                    }
                    else
                    {
                        result = fnum / secnum;
                        System.out.println("Result: " + result);
                    }
                    break;

                case 5:
                    if (secnum == 0)
                    {
                        System.out.println("Cannot find modulus with zero");
                    }
                    else
                    {
                        result = fnum % secnum;
                        System.out.println("Result: " + result);
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            if (choice >= 1 && choice <= 3)
            {
                System.out.println("Result: " + result);
            }
        }

        sc.close();
    }
}