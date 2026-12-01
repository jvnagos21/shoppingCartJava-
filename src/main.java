import java.util.Scanner;

public class main {
    public static void main(String[] args){
        // SHOPPING CART PROGRAM //

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        String currency_BR = "R" + currency;
        double total;

        //ITEM QUESTION
        System.out.println("What item would you like to buy: " );
        item = scanner.nextLine();

        //PRICE QUESTION
        System.out.println("What is the price for each: ");
        price = scanner.nextDouble();

        //QUANTITY QUESTION

        System.out.println("How many would you like:");
        quantity = scanner.nextInt();

        //TOTAL FORMULA

        total = price * quantity;

        // FINAL MESSAGE

        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency_BR + total);




        scanner.close();

    }
}
