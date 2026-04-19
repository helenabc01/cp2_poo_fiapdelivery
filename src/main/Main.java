package main;

import model.*;
import model.Caminhao;
import model.Moto;

public class Main {
    public static void main(String[] args) {
        // 1. Criando os veículos (Caminhão e Moto)
        Caminhao caminhao = new Caminhao("BRA-2026", 5000.0, 3);
        Moto moto = new Moto("MOTO-777", 25.0);
        moto.setHasBau(true); // Ativando o baú da moto

        // 2. Criando pacotes de teste
        Pacote p1 = new Pacote("ID-001", StatusPacote.PENDENTE, 10.0);
        Pacote p2 = new Pacote("ID-002", StatusPacote.PENDENTE, 5.0);
        Pacote p3 = new Pacote("ID-003", StatusPacote.PENDENTE, 4500.0);
        Pacote p4 = new Pacote("ID-004", StatusPacote.PENDENTE, 200.0);

        // 3. Criando as Rotas
        Rota rotaCaminhao = new Rota(caminhao);
        Rota rotaMoto = new Rota(moto);

        // Teste caminhão:
        System.out.println("=== TESTE DA ROTA DO CAMINHÃO ===");
        rotaCaminhao.mostrarInformacoes();

        rotaCaminhao.adicionarPacote(p1); // Sucesso
        rotaCaminhao.adicionarPacote(p3); // Sucesso (pesado, mas cabe)
        rotaCaminhao.adicionarPacote(p1); // Erro: Pacote já está na lista

        System.out.println("\nIniciando entregas do caminhão...");
        rotaCaminhao.realizarEntregas();

        System.out.println("\n-------------------------------------------");

        // Teste moto:
        System.out.println("=== TESTE DA ROTA DA MOTO ===");
        rotaMoto.mostrarInformacoes();
        System.out.println("A moto tem baú? " + (moto.hasBau() ? "Sim" : "Não"));

        rotaMoto.adicionarPacote(p2); // Sucesso (5kg)
        rotaMoto.adicionarPacote(p4); // Erro: Peso excedido (200kg não cabe em 25kg)

        System.out.println("\nIniciando entregas da moto...");
        rotaMoto.realizarEntregas();

        System.out.println("\n-------------------------------------------");

        // Teste de rota vazia
        System.out.println("=== TESTE DE ROTA VAZIA ===");
        Rota rotaVazia = new Rota(moto);
        rotaVazia.realizarEntregas(); // Deve dizer que não há nada para entregar
    }
}