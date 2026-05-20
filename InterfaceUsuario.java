/*
 * PUC-PR
 * Aluno de Análise e Desenvolvimento de Sistemas (ADS)
 * Israel Monteiro Ferreira da Silva
*/
package util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
import java.io.File;

import modelo.*;

import static main.Corretora.salvaFinanciamentos;

public class InterfaceUsuario {

    public static double validarDadosDouble(String mensagem, boolean nuloValido, boolean negativoValido) { // Permite que o usuário foneça apenas numeros reais

        double inputDouble;
        Scanner scanner = new Scanner(System.in);

        System.out.print(mensagem);

        try {
            inputDouble = scanner.nextDouble();
        } catch (java.util.InputMismatchException error) {
            System.out.println("Digite apenas números!");
            scanner.nextLine();
            inputDouble = validarDadosDouble(mensagem, nuloValido, negativoValido);
        }

        if ((inputDouble == 0 && !nuloValido) || (inputDouble < 0 && !negativoValido)) {
            System.out.println("Valor inválido!");
            scanner.nextLine();
            inputDouble = validarDadosDouble(mensagem, nuloValido, negativoValido);
        }

        return inputDouble;
    }

    public static int validarDadosInt(String mensagem, boolean nuloValido, boolean negativoValido) { // Permite que o usuário foneça apenas numeros inteiros

        int inputInt;
        Scanner scanner = new Scanner(System.in);

        System.out.print(mensagem);

        try {
            inputInt = scanner.nextInt();
        } catch (java.util.InputMismatchException error) {
            System.out.println("Digite apenas números inteiros!");
            scanner.nextLine();
            inputInt = validarDadosInt(mensagem, nuloValido, negativoValido);
        }

        if ((inputInt == 0 && !nuloValido) || (inputInt < 0 && !negativoValido)) {
            System.out.println("Valor inválido!");
            scanner.nextLine();
            inputInt = validarDadosInt(mensagem, false, negativoValido);
        }

        return inputInt;
    }

    public static String validarDadosString(String mensagem) { // Maneja possíveis excessões causadas ao receber uma String

        String inputString;
        Scanner scanner = new Scanner(System.in);

        System.out.print(mensagem);

        try {
            inputString = scanner.next();
        } catch (RuntimeException e) {
            System.out.println("ERRO!");
            scanner.nextLine();
            inputString = validarDadosString(mensagem);
        }

        return inputString;
    }

    public static void listaFinanciamentos(ArrayList<Financiamento> financiamentos){ // funçao para listar todos os financiamentos de uma ArrayList<Financiamento>
        for (Financiamento financiamento : financiamentos) {
            System.out.println("\nFINANCIAMENTO - " + (financiamentos.indexOf(financiamento) + 1));
            System.out.println(financiamento.financiamentoToString());
            System.out.println("--------------------------------------");
        }
    }

    private static void removerFinanciamentos (String caminhoArquivo){ // Função para apagar todos os financiamentos salvos
        File Financiamentos = new File(caminhoArquivo);
        int tentativas = 0;
        while(tentativas < 3) { // A função tenta até 3 vezes apagar o arquivo e criar um outro com o mesmo nome
            if (Financiamentos.delete()) {
                try {
                    Financiamentos.createNewFile();
                    break;
                } catch (IOException e) {
                    System.out.println("NÃO FOI POSSIVÉL APAGAR OS FINANCIAMENTOS");
                    tentativas++;
                }
            } else {
                System.out.println("NÃO FOI POSSIVÉL APAGAR OS FINANCIAMENTOS");
                tentativas++;
            }
        }
    }

    public static void sairDoPrograma(ArrayList<Financiamento> financiamentosPermanente, ArrayList<Financiamento> financiamentos){ // O usuário pode sair de duas formas: a partir do menu de opções ou logo após realizar uma operação

        listaFinanciamentos(financiamentos); // Após o usuário informar todos os financiamentos os financiamentos escritos por ele são mostrados

        Scanner scanner = new Scanner(System.in);
        while (!financiamentos.isEmpty()){ // Caso ainda haja objetos Financiamento no ArrayList "buffer" o usuário tem a opção de salvar ou não
            System.out.print("Gostaria de salvar esses financiamentos? (s/n): ");
            String input = scanner.nextLine().toLowerCase().replaceAll("\\s",""); // Transforma as letras em minúsculas e remove espaços;
            if (Objects.equals(input,"não") || Objects.equals(input,"n") || Objects.equals(input,"nao")){
                System.out.println("SAINDO DO PROGRAMA...");
                System.exit(0); // caso o usuário não queira salvar os financiamentos, nada é feito com o arquivo;
            }
            else if (Objects.equals(input,"sim") || Objects.equals(input,"s")){
                financiamentosPermanente.addAll(financiamentos); // Caso o usuário escolha salvar os financiamentos, todos os financiamentos do buffer são adicionados no ArrayList permanente;
                salvaFinanciamentos(financiamentosPermanente); // O ArrayList permanente é então salvo no arquivo Financiamentos.teste
                System.out.println("FINANCIAMENTOS SALVOS COM SUCESSO!");
                System.out.println("SAINDO DO PROGRAMA...");
                System.exit(0);
            } else {
                System.out.println("Comando inválido!");
            }
        }
        System.out.println("SAINDO DO PROGRAMA..."); // Caso o buffer esteja vazio, nada é feito com o arquivo
        System.exit(0);
    }

    public static Financiamento input(ArrayList<Financiamento> financiamentosPermanente, ArrayList<Financiamento> financiamentos){

        double valorImovel;
        double taxaJurosAnual;
        double areaConstruida = 0;
        double areaTerreno = 0;
        double desconto = 0;
        int prazoFinanciamento;
        int inputPrincipal;
        int vagasGaragem = 0;
        int numeroAndar = 0;
        int removerFinanciamento;
        String zona = "";

        System.out.println("\n---------- OPERAÇÕES ----------");
        System.out.println("1. Financiar Casa;");
        System.out.println("2. Financiar Apartamento;");
        System.out.println("3. Financiar Terreno;");
        System.out.println("4. Deletar Financiametos Salvos;");
        System.out.println("5. Listar Todos os Financiamentos da Sessão;");
        System.out.println("6. Listar Todos os Financiamentos Salvos;");
        System.out.println("9. Sair;");
        System.out.println("--------------------------------------\n");

        while (true) {
            inputPrincipal = validarDadosInt("Digite a operação que gostaria de realizar (digite apenas números): ", false, false);
            if (inputPrincipal > 6 && inputPrincipal != 9) {
                System.out.println("OPÇÃO INVÁLIDA!");
                continue;
            }
            break;
        }

        if (inputPrincipal == 9){
            sairDoPrograma(financiamentosPermanente, financiamentos);
        }

        if (inputPrincipal == 5) {
            if (financiamentos.isEmpty()) {
                System.out.println("NÃO HÁ FINANCIAMENTOS NA SESSÃO!");
                return null;
            }
            listaFinanciamentos(financiamentos);
            return null;
        }

        if (inputPrincipal == 6) {
            if (financiamentosPermanente.isEmpty()) {
                System.out.println("NÃO HÁ FINANCIAMENTOS SALVOS!");
                return null;
            }
            listaFinanciamentos(financiamentosPermanente);
            return null;
        }

        if (inputPrincipal == 4){
            if (financiamentosPermanente.isEmpty()){
                System.out.println("NÃO HÁ FINANCIAMENTOS SALVOS!");
                return null;
            }
            listaFinanciamentos(financiamentosPermanente);
            String mensagem = "Digite o numero do financiamento que quer remover (1 até " + financiamentosPermanente.size() + ") (ou 0 para remover todos os financiamentos): ";
            removerFinanciamento = validarDadosInt(mensagem,true,false);
            if (removerFinanciamento == 0){
                financiamentosPermanente.removeAll(financiamentosPermanente);
                removerFinanciamentos("Financiamentos.teste");
                System.out.println("TODOS OS FINANCIAMENTOS FORAM APAGADOS!");
            }
            else if (removerFinanciamento <= financiamentosPermanente.size()){
                financiamentosPermanente.remove(removerFinanciamento-1);
                salvaFinanciamentos(financiamentosPermanente);
                System.out.println("FINANCIAMENTO REMOVIDO COM SUCESSO!");
            }
            else {
                System.out.println("FINANCIAMENTO NÃO EXISTE!");
            }
            return null;
        }

        valorImovel = validarDadosDouble("Digite o valor do Imóvel: ", false, false);


        while (true) {
            taxaJurosAnual = validarDadosDouble("Digite a taxa de juros anual (em %, apenas números): ",  false, false);

            if (taxaJurosAnual >= 25) {
                System.out.println("Taxa de juros excessiva! Por favor, digite um valor menor.");
                continue;
            } else if (taxaJurosAnual <= 5) {
                System.out.println("Taxa de juros muito baixa! Por favor, digite um valor maior (em %, apenas números).");
                continue;
            }
            taxaJurosAnual = taxaJurosAnual / 100;
            break;
        }

        while (true) {
            prazoFinanciamento = validarDadosInt("Digite o prazo de financiamento: ", false, false);
            if (prazoFinanciamento > 35) {
                System.out.println("Tempo de financiamento excessivo! Por favor, digite um valor menor.");
                continue;
            }
            break;
        }

        if (inputPrincipal == 1){
            areaConstruida = validarDadosDouble("Digite o valor da área construida (em m²): ", false, false);
            areaTerreno = validarDadosDouble("Digite o valor do terreno (em m²): ", false, false);
            desconto = validarDadosDouble("Digite o valor do desconto (se houver): ", true, false);
        }

        else if (inputPrincipal == 2){
            vagasGaragem = validarDadosInt("Digite o número de vagas de garagem: ", true, false);
            numeroAndar = validarDadosInt("Digite o número do andar: ", true, false);
        }

        else if (inputPrincipal == 3){
            while (true) {
                zona = validarDadosString("Digite qual é a zona do terreno (comercial ou residencial): ").toLowerCase().replaceAll("\\s","");
                if (!Objects.equals(zona, "residencial") && !Objects.equals(zona, "comercial")) {
                    System.out.println("OPÇÃO INVÁLIDA, DIGITE APENAS 'residencial' OU 'comercial'");
                    continue;
                }
                break;
            }
        }

        switch (inputPrincipal) {
            case 1 -> {
                return new Casa(valorImovel, taxaJurosAnual, prazoFinanciamento, areaConstruida, areaTerreno, desconto);
            }
            case 2 -> {
                return new Apartamento(valorImovel, taxaJurosAnual, prazoFinanciamento, vagasGaragem, numeroAndar);
            }
            case 3 -> {
                return new Terreno(valorImovel, taxaJurosAnual, prazoFinanciamento, zona);
            }
            default -> {
                return null;
            }
        }
    }
}