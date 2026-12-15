package secao08.aula74.application;

import secao08.aula74.entities.Product;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Product a;
        a = new Product();

        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        a.name = sc.next();
        System.out.print("Price: ");
        a.price = sc.nextDouble();
        System.out.print("Quantity: ");
        a.quantity = sc.nextInt();

        System.out.println(a.total());






        sc.close();
    }
}
