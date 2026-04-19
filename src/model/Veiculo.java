package model;

public class Veiculo {
    // criação de uma nova classe para aplicação do conceito de herança padronizando os parametros de veiculos

    // métodos privados para evitar o acesso direto de outras classes
    private final String placa;  // defininco final para n ter opção de troca, por isso n foi criado o metodo set  
    private double capacidadeKg;

    public Veiculo(String placa, double capacidadeKg){
        this.placa = placa;
        this.capacidadeKg = capacidadeKg;
    }

    // criação dos métodos getters e setters para garantir a segurança da classe e controle de alteração 
    public String getPlaca() {
        return placa;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public void setCapacidadeKg(double capacidadeKg) {
        this.capacidadeKg = capacidadeKg;
    }
}
