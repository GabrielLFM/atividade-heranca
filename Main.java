package exercicioVeiculosPt2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Carro car = new Carro("Renault Kwid");
        Onibus bus = new Onibus("Mercedes");
        Bicicleta bike = new Bicicleta("Perifa");

        System.out.println("Quantas Paradas?");
        bus.setNumeroParadas(sc.nextInt());

      car.calcularTempo(100);
      bus.calcularTempo(100);
      bike.calcularTempo(100);

    }
}
