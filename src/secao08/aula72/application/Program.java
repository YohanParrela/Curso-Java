package secao08.aula72.application;

import secao08.aula72.entities.Triangle;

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

        double p = (a.a + a.b + a.c) / 2.0;
        double areaA = Math.sqrt(p * (p - a.a) * (p - a.b) * (p - a.c));

        p = (b.a + b.b + b.c) / 2.0;
        double areaB = Math.sqrt(p * (p - b.a) * (p - b.b) * (p - b.c));

        System.out.printf("Triangle A area: %.4f%n", areaA);
        System.out.printf("Triangle B area: %.4f%n", areaB);

        if(areaA > areaB){
            System.out.println("Larger area is: A");
        }else{
            System.out.println("Larger area is: B");
        }
    }
}
