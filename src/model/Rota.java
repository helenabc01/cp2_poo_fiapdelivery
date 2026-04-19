package model;

import model.Pacote;
import model.Veiculo;

import java.util.ArrayList;
import java.util.List;

public class Rota {
    private List<Pacote> pacotes;
    private Veiculo veiculo;

    public Rota(Veiculo veiculo) {
        this.veiculo = veiculo;
        this.pacotes = new ArrayList<>();
    }

    public void adicionarPacote(Pacote novoPacote) {
        //  Verificar se o pacote já existe na lista :
        for (int i = 0; i < pacotes.size(); i++) {
            Pacote p = pacotes.get(i);
            if (p.getCodigo().equals(novoPacote.getCodigo())) {
                System.out.println("Erro: Esse pacote já está na lista.");
                return;
            }
        }

        // 2. Calcula o peso total que já temos na lista :
        double pesoTotalNaRota = 0;
        for (int i = 0; i < pacotes.size(); i++) {
            pesoTotalNaRota = pesoTotalNaRota + pacotes.get(i).getPesoKg();
        }

        // 3. Verifica se o novo pacote cabe no veículo:
        if (pesoTotalNaRota + novoPacote.getPesoKg() > veiculo.getCapacidadeKg()) {
            System.out.println("Peso excedido");
        } else {
            // Se passou por todos os testes, adiciona
            this.pacotes.add(novoPacote);
            System.out.println("Pacote adicionado com sucesso!");
        }
    }

    public void realizarEntregas() {
        if (pacotes.size() == 0) {
            System.out.println("Não há nada para entregar.");
            return;
        }

        // Muda status
        for (int i = 0; i < pacotes.size(); i++) {
            Pacote p = pacotes.get(i);

            p.atualizarStatus(StatusPacote.A_CAMINHO);
            System.out.println("Saindo para entregar: " + p.getCodigo());

            p.atualizarStatus(StatusPacote.ENTREGUE);
            System.out.println("O pacote " + p.getCodigo() + " foi entregue!");
        }
    }

    public void mostrarInformacoes() {
        System.out.println("Veículo: " + veiculo.getPlaca());
        System.out.println("Quantidade de pacotes: " + pacotes.size());
    }
}