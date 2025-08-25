package exercicioVeiculosPt2;
import java.util.Scanner;

public class Carro extends Veiculo {

    public Carro(String modelo) {
        super(modelo);
    }

    @Override
    public void calcularTempo(float distancia) {
        double tempo = distancia/80;
        int horas = (int) tempo;
        double minutoFracao = (tempo - horas);
        int minuto = (int) (minutoFracao*60);
        System.out.println("Tempo de Carro: " + horas + " horas e " + minuto + " minutos.");
    }
}
