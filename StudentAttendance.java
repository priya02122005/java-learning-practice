import java.util.Scanner;

public class StudentAttendance
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int totalDays = 30;
        int presentDays = 0;
        double attendance = 0;

        while (true)
        {
            System.out.println();
            System.out.println("----- ATTENDANCE SYSTEM -----");
            System.out.println("1. Enter Present Days");
            System.out.println("2. Check Attendance");
            System.out.println("3. Check Eligibility");
            System.out.println("4. Check Attendance Status");
            System.out.println("5. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.println("Enter present days:");
                    presentDays = sc.nextInt();

                    if (presentDays >= 0 && presentDays <= totalDays)
                    {
                        attendance = (presentDays / 30.0) * 100;
                        System.out.println("Present Days: " + presentDays);
                        System.out.println("Attendance: " + attendance + "%");
                    }
                    else
                    {
                        System.out.println("Invalid number of days");
                    }
                    break;

                case 2:
                    attendance = (presentDays / 30.0) * 100;

                    System.out.println("Present Days: " + presentDays);
                    System.out.println("Total Working Days: " + totalDays);
                    System.out.println("Attendance: " + attendance + "%");
                    break;

                case 3:
                    attendance = (presentDays / 30.0) * 100;

                    if (attendance >= 75)
                    {
                        System.out.println("Eligible for Exam");
                    }
                    else
                    {
                        System.out.println("Not Eligible for Exam");
                    }
                    break;

                case 4:
                    attendance = (presentDays / 30.0) * 100;

                    if (attendance >= 90)
                    {
                        System.out.println("Attendance Status: Excellent");
                    }
                    else if (attendance >= 80)
                    {
                        System.out.println("Attendance Status: Very Good");
                    }
                    else if (attendance >= 75)
                    {
                        System.out.println("Attendance Status: Good");
                    }
                    else
                    {
                        System.out.println("Attendance Status: Poor");
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

            if (choice == 5)
            {
                break;
            }
        }

        sc.close();
    }
}