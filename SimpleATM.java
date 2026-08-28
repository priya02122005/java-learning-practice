import java.util.Scanner;

public class SimpleATM
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int balance = 10000;

        while (true)
        {
            System.out.println();
            System.out.println("----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("Current Balance: ₹" + balance);
                    break;

                case 2:
                    System.out.println("Enter deposit amount:");
                    int deposit = sc.nextInt();

                    balance = balance + deposit;

                    System.out.println("Amount Deposited: ₹" + deposit);
                    System.out.println("Current Balance: ₹" + balance);
                    break;

                case 3:
                    System.out.println("Enter withdrawal amount:");
                    int withdraw = sc.nextInt();

                    if (withdraw > balance)
                    {
                        System.out.println("Insufficient Balance");
                    }
                    else
                    {
                        balance = balance - withdraw;

                        System.out.println("Amount Withdrawn: ₹" + withdraw);
                        System.out.println("Current Balance: ₹" + balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

            if (choice == 4)
            {
                break;
            }
        }

        sc.close();
    }
}