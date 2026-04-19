package model;

public class Pacote {
    private final String codigo;
    private double pesoKg;
    private StatusPacote status;


    public Pacote(String codigo, StatusPacote status, double pesoKg) {
        this.codigo = codigo;
        this.status = status;
        this.pesoKg = pesoKg;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if(pesoKg <= 0) {
            System.out.println("Peso deve ser maior que 0");
            return;
        }
        this.pesoKg = pesoKg;
    }

    public StatusPacote getStatus() {
        return status;
    }

    public void setStatus(StatusPacote status) {
        this.status = status;
    }

    public void atualizarStatus(StatusPacote novoStatus) {
        this.status = novoStatus;
        System.out.println("Pacote " + codigo + " atualizado para: " + status.getDescricao());
    }
}
