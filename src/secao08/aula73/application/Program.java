package secao08.aula73.application;

import secao08.aula73.entities.Triangle;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Triangle a,b;
        a = new Triangle();
        b = new Triangle();

        System.out.println("Enter the measures of triangle A: ");
        a.a = sc.nextDouble();
        a.b = sc.nextDouble();
        a.c = sc.nextDouble();

        System.out.println("Enter the measures of triangle B: ");
        b.a = sc.nextDouble();
        b.b = sc.nextDouble();
        b.c = sc.nextDouble();

        double areaA = a.area();
        double areaB = b.area();

        System.out.printf("Triangle A area: %.4f%n", areaA);
        System.out.printf("Triangle B area: %.4f%n", areaB);

        if(areaA > areaB){
            System.out.println("Larger area is: A");
        }else{
            System.out.println("Larger area is: B");
        }
    }
}
