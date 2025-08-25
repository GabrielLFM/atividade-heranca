package exercicioVeiculosPt2;

public class Veiculo {

    private String modelo;
    public Veiculo(String modelo) {
        this.modelo = modelo;

    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void calcularTempo(float distancia) {
       double tempo = distancia/0;
        System.out.println("Tempo: " + tempo);
    }

}
