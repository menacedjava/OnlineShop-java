import java.util.Scanner;

public class OnlineShopApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();

        shop.addUser(new Admin(1, "admin", "adminpass"));
        shop.addUser(new Customer(2, "user1", "userpass"));
        shop.addUser(new Customer(3, "user2", "userpass"));

        shop.addProduct(new Product(1, "Notebook", 999.99, "Electrics", 10));
        shop.addProduct(new Product(2, "Book", 19.99, "Books", 50));
        shop.addProduct(new Product(3, "Phone", 499.99, "Electrics", 20));

        while (true) {
            System.out.println("\n Welcome to our shop");
            System.out.println("1. Log in");
            System.out.println("2. Log out");
            System.out.print("Choose an option: ");
            int mainChoice = scanner.nextInt();
            scanner.nextLine();

            if (mainChoice == 2) {
                System.out.println("Exiting...");
                break;
            } else if (mainChoice == 1) {
                System.out.print("Enter username: ");
                String username = scanner.nextLine();
                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                User loggedUser = null;
                for (User user : shop.getUserList()) {
                    if (user.login(username, password)) {
                        loggedUser = user;
                        break;
                    }
                }

                if (loggedUser != null) {
                    System.out.println("Log in successfully Role:" + loggedUser.getRole());
                    loggedUser.showMenu(shop, scanner);
                } else {
                    System.out.println("Invalid username or password.");
                }
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    }
