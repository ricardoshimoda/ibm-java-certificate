import java.util.Scanner;


public class BooksMenu {
    private static Book getExpensiveBook(Book book1, Book book2) {
        if (book1.getPrice()<book2.getPrice()) {
            return book2;
        } else {
            return book1;
        }
    }

	public static void main(String s[]) {
		Scanner scanner = new Scanner(System.in);
		Book[] books = new Book[10];
		int bkIdx = 0;
		while(true) {
			System.out.println(	"Press 1 to view books, " +
								"\n2 to add books, "+
								"\n3 to change the price of a book" +
								"\n4 to compare the books, any other key to exit");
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
				System.out.println("How do you want to create a book object?"+
									"\nPress 1 for default constructor,"+ 
									"\n2 for creating a clone of an existing object " +
									"\nany other key for overloaded constructor");
				String constructor = scanner.nextLine();
				if (constructor.equals("1")) {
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
				} else if (constructor.equals("2")) {
					System.out.println("Enter the index of book to clone");
					int cloneIdx = Integer.parseInt(scanner.nextLine());
					try{
						if (books[cloneIdx] != null) {
							books[bkIdx++] = (Book)books[cloneIdx].clone();
						}
					} catch (CloneNotSupportedException e) {
						System.out.println("Cloning not supported for Book class, use another method to create a book");
					}
				} else {
					System.out.println("Enter book title");
					String tmpTitle = scanner.nextLine();
					System.out.println("Enter book author");
					String tmpAuthor = scanner.nextLine();
					System.out.println("Enter book price");
					float tmpPrice = Float.parseFloat(scanner.nextLine());
					books[bkIdx++] = new Book(tmpTitle, tmpAuthor, tmpPrice);
				}				
			} else if (userAction.equals("3")) {
				System.out.println("Enter index of book to change price");
				int bookIdx = Integer.parseInt(scanner.nextLine());
				if (books[bookIdx] != null) {
					System.out.println("Enter new price");
					float newPrice = Float.parseFloat(scanner.nextLine());
					books[bookIdx].setPrice(newPrice);
				} else {
					System.out.println("Book cannot be found at index "+bookIdx);
				}
			} else if (userAction.equals("4")) {
				System.out.println("Enter index of first book to compare");
				int book1Idx = Integer.parseInt(scanner.nextLine());
				System.out.println("Enter index of second book to compare");
				int book2Idx = Integer.parseInt(scanner.nextLine());

				if (books[book1Idx] != null && books[book2Idx] != null ) {
					System.out.println("The details of expensive book is \n"+getExpensiveBook(books[book1Idx],books[book2Idx]));
				} else {
					System.out.println("One of the books is null");
				}
			} else {
				break;
			}
		}
		System.out.println("Goodbye!");
		scanner.close();
	}
}
