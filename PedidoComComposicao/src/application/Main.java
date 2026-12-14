package application;
import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        IO.println("Enter client data:");
        IO.print("Name: ");
        String name = sc.nextLine();
        IO.print("Email: ");
        String email = sc.nextLine();
        IO.print("Birth date (DD/MM/YYYY): ");
        Date birthDate = sdf.parse(sc.nextLine());
        Client client = new Client(name, email, birthDate);

        IO.println();
        IO.println("Enter order data: ");
        Date moment = new Date();
        IO.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.nextLine());
        IO.print("How many items to this order? ");
        int n = sc.nextInt();
        sc.nextLine();
        Order order = new Order(moment, status, client);

        for (int i = 0; i < n; i++) {
            IO.println("Enter #" + (1+i) +" item data:");
            IO.print("Product name: ");
            String productName = sc.nextLine();
            IO.print("Product price: ");
            Double price = sc.nextDouble();
            IO.print("Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();
            Product product = new Product(productName, price);
            OrderItem item = new OrderItem(quantity, price, product);
            order.addItem(item);
        }

        IO.println();
        IO.println("ORDER SUMMARY:");
        IO.println(order);

        sc.close();
    }
}