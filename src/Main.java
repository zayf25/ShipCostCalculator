import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    double itemPrice =0.0;
    final double SHIP_RATE = 0.02;
    double shipCost = 0.0;
    double totalCost = 0.0;
    String trash = "";
    double totalPrice = 0.0;

        System.out.print("Enter the item price");
        if(in.hasNextDouble())
            itemPrice = in.nextDouble();
        in.nextLine();

            if (itemPrice >= SHIP_RATE)
            {
                shipCost = 0;
                totalCost = totalPrice;
            }
        }
    }