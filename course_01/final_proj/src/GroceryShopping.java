import java.util.Scanner;

/**
 * Extra Challenges
 * Additional challenges
    In this part of the project you are expected to complete the following tasks:
        Implement item search functionality
        Calculate average price
        Filter items below a certain price
        Calculate the total bill with discounts
        Implement inventory management

    Item Search Functionality
        Write a method called searchItem that takes a String array of items and a String item name as parameters.
        Use a for loop to iterate through the items array.
        If the item is found, print its index position. If the item is not found, print "Item not found."
        Call this method within your main program and test the method using different item names.

    Calculate Average Price
        Write a method called calculateAveragePrice that takes a float array of prices as a parameter.
        Use a for loop to sum all the prices in the array.
        Divide the total of all prices by the length of the array to find the average.
        Return the average price and print the average price in your main program.

    Filter Items Below a Certain Price
        Write a method called filterItemsBelowPrice that takes a String array of items and a float array of prices, along with a float threshold price.
        Use a for loop to check each price against the threshold.
        If the price is below the threshold, print the corresponding item name.
        Call this method using different threshold prices in your main program.

    Total Bill with Discounts
        Use conditional statements to implement the following logic:

            After calculating the total bill, check if the total exceeds $100.
            If the total exeeeds $100, apply a 10% discount on the total bill.
            Print both the original total and the discounted total.

    Inventory Management
        Implement the following logic within your purchase loop.

            Create an integer array named stock that corresponds to your items array, representing the stock available for each item.
            After a purchase is made, decrease the stock for that item by the quantity purchased.
            If a user tries to purchase an item that has insufficient stock, print a message indicating that the item is out of stock.

*/

class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

public class GroceryShopping {
	public static void main(String s[]) {

        Scanner scanner = new Scanner(System.in);


        String[] item = new String[10];
        float[] price = new float[10];

        // Populate the arrays with some sample data
        item[0] = "Apple"; price[0] = 0.50f;
        item[1] = "Banana"; price[1] = 0.30f;
        item[2] = "Bread"; price[2] = 2.00f;
        item[3] = "Milk"; price[3] = 1.50f;
        item[4] = "Eggs"; price[4] = 2.50f;
        item[5] = "Cheese"; price[5] = 3.00f;
        item[6] = "Chicken"; price[6] = 5.00f;
        item[7] = "Rice"; price[7] = 1.00f;
        item[8] = "Pasta"; price[8] = 1.20f;
        item[9] = "Tomato"; price[9] = 0.80f;


        while(true) {
            float totalBill = 0.0f;
            
            while (true) {
                try {
                    System.out.println("Enter the name of the item (or type 'finish' to end shopping):");
                    String inputItem = scanner.nextLine();

                    // Check if the user wants to finish shopping
                    if (inputItem.equalsIgnoreCase("finish")) {
                        System.out.println("Your total bill is: $" + totalBill);
                        System.out.println("Thank you for shopping with us!");
                        break; // Exit the inner loop
                    }
                    // Find the index of the item in the array
                    int itemIndex = -1;
                    for (int i = 0; i < item.length; i++) {
                        if (item[i].equalsIgnoreCase(inputItem)) {
                            itemIndex = i;
                            break;
                        }
                    }

                    // If the item is not found, throw the custom exception
                    if (itemIndex == -1) {
                        throw new ItemNotFoundException("Item '" + inputItem + "' not found. Please try again.");
                    }

                    // Ask for the quantity of the item
                    System.out.println("Enter the quantity of " + item[itemIndex] + ":");
                    int quantity = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character

                    // Calculate the cost for the item and add it to the total bill
                    float itemCost = price[itemIndex] * quantity;
                    totalBill += itemCost;

                    System.out.println("Added " + quantity + " x " + item[itemIndex] + " to the bill. Current total: $" + totalBill);

                } catch (ItemNotFoundException e) {
                    System.out.println(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Invalid input. Please try again.");
                    System.out.print(4);
                    scanner.nextLine(); // Clear the buffer
                }


            }
            String userInput = scanner.nextLine();
            if(userInput.equalsIgnoreCase("exit")) {
                System.out.println("Thank you for using the shopping cart. Goodbye!");
                break;
            }
        }
	}
}
