import java.util.Scanner;

/*
    Add a method to BooksMenu.java to compare the price of two books and return the most expensive of the two.
    Add a menu item 3, to compare the price of the books which will take the index of the books in the array and compare the prices.
    Hint: Use Scanner and Integer.parseInt to get the index number
 */
public class BooksMenu {
	public static void main(String s[]) {
		Scanner scanner = new Scanner(System.in);  // Create a Scanner object
		Book[] books = new Book[10];
		int bkIdx = 0;
		while(true) {
			System.out.println("Press 1 to view books, 2 to add books, any other key to exit");
			String userAction = scanner.nextLine();
			if (userAction.equals("1")) {
				for(int i=0;i<books.length;i++) {
					if(books[i] != null) {
						System.out.println(books[i]);
					}
				}
			} else if (userAction.equals("2")) {
				if(bkIdx == 10) {
					System.out.println("10 books added already. Cannot add any more books!");
					continue;
				}
				System.out.println("Enter book title");
				String tmpTitle = scanner.nextLine();
				System.out.println("Enter book author");
				String tmpAuthor = scanner.nextLine();
				System.out.println("Enter book price");
				float tmpPrice = Float.parseFloat(scanner.nextLine());
				Book bkTmp = new Book();
				bkTmp.setTitle(tmpTitle);
				bkTmp.setAuthor(tmpAuthor);
				bkTmp.setPrice(tmpPrice);
				books[bkIdx++] = bkTmp;

			} else {
				break;
			}
		}
	}
}
