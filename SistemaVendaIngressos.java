import java.util.Scanner;

public class SistemaVendaIngressos {

    public static void main(String[] args) {
        // Inicialização do sistema
        int totalIngressos = 70;
        double precoIngresso = 50.00;
        int ingressosDisponiveis = totalIngressos;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao sistema de venda de ingressos!");
        System.out.println("Temos um total de " + totalIngressos + " ingressos disponíveis.");
        System.out.println("O valor por ingresso é de R$" + String.format("%.2f", precoIngresso));
        
        // Loop principal para a venda de ingressos
        while (true) {
            System.out.println("\n-------------------------------------------");
            System.out.println("Ingressos disponíveis: " + ingressosDisponiveis);
            System.out.print("Quantos ingressos você gostaria de comprar? (Digite 0 para sair): ");
            
            int quantidadeDesejada = 0;
            try {
                quantidadeDesejada = scanner.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa o buffer do scanner
                continue; // Volta para o início do loop
            }

            // Opção para sair do sistema
            if (quantidadeDesejada == 0) {
                System.out.println("Obrigado por utilizar nosso sistema. Volte sempre!");
                break; // Sai do loop 'while'
            }

            // Validação da quantidade de ingressos
            if (quantidadeDesejada < 1) {
                System.out.println("A quantidade de ingressos deve ser pelo menos 1.");
            } else if (quantidadeDesejada > ingressosDisponiveis) {
                System.out.println("Desculpe, só temos " + ingressosDisponiveis + " ingressos disponíveis.");
            } else {
                // Processo de compra
                double valorTotal = quantidadeDesejada * precoIngresso;
                System.out.println("O valor total da sua compra é de R$" + String.format("%.2f", valorTotal));
                System.out.print("Deseja confirmar a compra? (s/n): ");

                String confirmacao = scanner.next();
                if (confirmacao.equalsIgnoreCase("s")) {
                    ingressosDisponiveis -= quantidadeDesejada;
                    System.out.println("Compra realizada com sucesso! Você comprou " + quantidadeDesejada + " ingresso(s).");
                } else {
                    System.out.println("Compra cancelada. Nenhum ingresso foi vendido.");
                }
            }
        }
        
        scanner.close(); // Fecha o scanner ao finalizar o programa
    }
}