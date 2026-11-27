package br.com.smartdesk;

import java.util.Scanner;

import br.com.smartdesk.model.Solicitacao;
import br.com.smartdesk.atendimento.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Atendente suporte = new AtendenteSuporte();
        Atendente financeiro = new AtendenteFinanceiro();
        Atendente comercial = new AtendenteComercial();
        Atendente geral = new AtendenteGeral();

        suporte.setProximo(financeiro)
               .setProximo(comercial)
               .setProximo(geral);

        System.out.println("===== SMARTDESK =====");
        System.out.println("Categorias: SUPORTE, FINANCEIRO, COMERCIAL");

        System.out.print("Digite a categoria: ");
        String categoria = scanner.nextLine()
                .trim().toUpperCase();

        System.out.print("Descreva sua solicitacao: ");
        String descricao = scanner.nextLine().trim();

        if (categoria.isEmpty() || descricao.isEmpty()) {
            System.out.println("Erro: preencha todos os campos.");
        } else {
            Solicitacao solicitacao =
                    new Solicitacao(categoria, descricao);

            String resultado = suporte.atender(solicitacao);

            System.out.println("\nResultado:");
            System.out.println(resultado);
        }

        scanner.close();
    }
}
