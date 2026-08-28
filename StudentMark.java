import java.util.Scanner;

public class StudentMark
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Tamil mark:");
        int s1mark = sc.nextInt();

        System.out.println("Enter English mark:");
        int s2mark = sc.nextInt();

        System.out.println("Enter Maths mark:");
        int s3mark = sc.nextInt();

        System.out.println("Enter Science mark:");
        int s4mark = sc.nextInt();

        System.out.println("Enter Computer mark:");
        int s5mark = sc.nextInt();

        int total = s1mark + s2mark + s3mark + s4mark + s5mark;

        double average = total / 5.0;

        String grade;

        if (average >= 90)
        {
            grade = "A";
        }
        else if (average >= 80)
        {
            grade = "B";
        }
        else if (average >= 70)
        {
            grade = "C";
        }
        else if (average >= 60)
        {
            grade = "D";
        }
        else if (average >= 50)
        {
            grade = "E";
        }
        else
        {
            grade = "F";
        }

        String result;

        if (s1mark >= 35 && s2mark >= 35 && s3mark >= 35 &&
            s4mark >= 35 && s5mark >= 35)
        {
            result = "PASS";
        }
        else
        {
            result = "FAIL";
        }

        System.out.println();
        System.out.println("----- STUDENT RESULT -----");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);

        sc.close();
    }
}