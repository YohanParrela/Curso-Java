package secao08.aula74a75a76.Exercicio_Fixacao.application;

import secao08.aula74a75a76.Exercicio_Fixacao.entities.Carro;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Carro carro = new Carro();

        System.out.print("Modelo: ");
        carro.modelo = sc.nextLine();



        System.out.print("Consumo (km/l): ");
        carro.consumo = sc.nextDouble();



        System.out.print("Combustivel: ");
        carro.combustivel = sc.nextDouble();



        System.out.print(carro.toString());

        System.out.println();

        System.out.print("Litros para abastecer: ");
        Double combustivel = sc.nextDouble();
        carro.abastecer(combustivel);

        System.out.print(carro.toString());

        System.out.println();

        System.out.print("Distancia da viagem: ");
        Double km = sc.nextDouble();
        System.out.println(carro.viagem(km));
        System.out.print(carro.toString());



        sc.close();

    }
}
