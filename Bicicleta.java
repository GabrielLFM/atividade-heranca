package exercicioVeiculosPt2;

import java.util.Scanner;

public class Bicicleta extends Veiculo {

    public Bicicleta(String modelo) {
        super(modelo);
    }

    Scanner sc = new Scanner(System.in);


    @Override
    public void calcularTempo(float distancia) {
        double tempo = distancia/20;
        int horas = (int) tempo;
        double minutoFracao = (tempo - horas);
        int minuto = (int) (minutoFracao*60);
        System.out.println("Tempo de Bicicleta: " + horas + " horas e " + minuto + " minutos.");

    }
}
