package model;
import model.Veiculo;

public class Caminhao extends Veiculo { // herdando os atributos da classe mãe
    private int eixos;

    public Caminhao(String placa, double capacidadeKg, int eixos) {
        super(placa, capacidadeKg);
        this.eixos = eixos;
    }

    public int getEixos() {
        return eixos;
    }

    public void setEixos(int eixos) {
        if(eixos < 2) {
            System.out.println("Não é possível ter um Caminhão com menos de 2 eixos");
            return;
        }
        this.eixos = eixos;
    }
}


