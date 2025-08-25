package exercicioVeiculosPt2;

import java.util.Scanner;

public class Onibus extends Veiculo {

     private int numeroParadas;

    public void setNumeroParadas(int numeroParadas) {
        this.numeroParadas = numeroParadas;
    }

    public Onibus(String modelo) {
        super(modelo);
    }


    public void calcularTempo(float distancia) {
        double tempo = distancia/60;
        tempo = (numeroParadas*0.25)+tempo;
        int horas = (int) tempo;
        double minutoFracao = (tempo - horas);
        int minuto = (int) (minutoFracao*60);

        System.out.println("Tempo de Onibus: " + horas + " horas e " + minuto + " minutos.");
    }
}
