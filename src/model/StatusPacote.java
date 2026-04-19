package model;

public enum StatusPacote {
    PENDENTE("Pendente"),
    A_CAMINHO("A caminho"),
    ENTREGUE("Entregue");

    private final String descricao;

    StatusPacote(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}