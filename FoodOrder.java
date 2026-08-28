import java.util.Scanner;

public class FoodOrder
{
    public static void main(String[] args)  
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- FOOD MENU -----");
        System.out.println("1. Pizza      - ₹200");
        System.out.println("2. Burger     - ₹120");
        System.out.println("3. Fried Rice - ₹150");
        System.out.println("4. Noodles    - ₹130");
        System.out.println("5. Exit");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        String food = "";
        int price = 0;

        switch (choice)
        {
            case 1:
                food = "Pizza";
                price = 200;
                break;

            case 2:
                food = "Burger";
                price = 120;
                break;

            case 3:
                food = "Fried Rice";
                price = 150;
                break;

            case 4:
                food = "Noodles";
                price = 130;
                break;

            case 5:
                System.out.println("Thank you!");
                break;

            default:
                System.out.println("Invalid choice");
        }

        if (choice >= 1 && choice <= 4)
        {
            System.out.println("You selected: " + food);
            System.out.println("Price: ₹" + price);

            System.out.println("Enter quantity:");
            int quantity = sc.nextInt();

            int total = price * quantity;

            double discount;

            if (total >= 500)
            {
                discount = total * 0.10;
            }
            else
            {
                discount = 0;
            }

            double finalAmount = total - discount;

            System.out.println();
            System.out.println("----- ORDER BILL -----");
            System.out.println("Food: " + food);
            System.out.println("Price: ₹" + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Total: ₹" + total);
            System.out.println("Discount: ₹" + discount);
            System.out.println("Final Amount: ₹" + finalAmount);
        }

        sc.close();
    }
}