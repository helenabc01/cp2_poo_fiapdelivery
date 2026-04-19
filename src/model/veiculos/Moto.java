package model;
import model.Veiculo;

public class Moto extends Veiculo { // herdando os atributos da classe mãe
    private boolean bau;

    public Moto(String placa, double capacidadeKg) {
        super(placa, capacidadeKg);
    }

    public boolean hasBau() {
        return bau;
    }

    public void setHasBau(boolean bau) {
        this.bau = bau;
    }
}
