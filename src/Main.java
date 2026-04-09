import java.util.ArrayList;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookManager manager = new BookManager();
        while(true){
            System.out.println("========= MENU ========");
            System.out.println("1. add book");
            System.out.println("2. update book");
            System.out.println("3. delete book");
            System.out.println("4. find book by author");
            System.out.println("5. display books");
            System.out.println("6. end");
            System.out.print("Your choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Enter book title: ");
                    String title1 = sc.nextLine();
                    System.out.print("Enter book author: ");
                    String author1 = sc.nextLine();
                    System.out.print("Enter book published_year: ");
                    int publishedYear1 = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter book price: ");
                    double price1 = Double.parseDouble(sc.nextLine());
                    manager.add_book(new Book(title1, author1, publishedYear1, price1));
                    break;
                case 2:
                    System.out.print("Enter ID to update: ");
                    int id2 = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter new book title: ");
                    String title2 = sc.nextLine();
                    System.out.print("Enter new book author: ");
                    String author2 = sc.nextLine();
                    System.out.print("Enter new book published_year: ");
                    int publishedYear2 = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter new book price: ");
                    double price2 = Double.parseDouble(sc.nextLine());
                    manager.update_book(id2, new Book(title2, author2, publishedYear2, price2));
                    System.out.println("Book updated");
                    break;
                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id3 = Integer.parseInt(sc.nextLine());
                    manager.delete_book(id3);
                    System.out.println("Book deleted");
                    break;
                case 4:
                    System.out.print("Enter author to find: ");
                    String author3 = sc.nextLine();
                    ArrayList<Book> res = manager.find_books_by_author(author3);
                    if (res.isEmpty()) {
                        System.out.println("No books found");
                    }
                    else {
                        System.out.println("Books found:");
                        for (Book book : res) {
                            System.out.println(book.toString());
                        }
                    }
                    break;
                case 5:
                    manager.list_all_books();
                    break;
                case 6:
                    System.out.println("Bye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}