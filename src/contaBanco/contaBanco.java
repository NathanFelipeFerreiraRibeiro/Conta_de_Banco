package contaBanco;

import java.util.Scanner;

public class contaBanco {
    public static void main(String[] args) {
        criarContaBanco novaConta = new criarContaBanco();
        Scanner digitar = new Scanner(System.in);

        System.out.println("******************************************");
        System.out.println("* Olá, seja bem-vindo ao banco Gafanhoto *");
        System.out.println("******************************************");


        System.out.println("Você já tem conta aberta [S/N]: ");
        String respTemConta = digitar.next().toLowerCase();

        if (respTemConta.equals("n")) {
            System.out.print("\nVocê deseja abrir uma conta [S/N]: ");
            String respAbrirConta = digitar.next().toLowerCase();

            if (respAbrirConta.equals("s")) {
                System.out.printf("Qual o seu nome: ");
                novaConta.setDono(digitar.next());
            }

            if (respAbrirConta.equals("s")) {

                escolhaTipoConta escolha = new escolhaTipoConta();
                escolha.escolherTipo(novaConta);

                if (novaConta.isStatus()) {
                    System.out.println("\nDono da conta: " + novaConta.getDono());
                    System.out.println("Tipo de conta: " + novaConta.getTipo());
                    System.out.println("Número da conta: " + novaConta.getNumConta());
                    System.out.printf("Saldo atual: R$ %.2f%n", novaConta.getSaldo());

                    System.out.println();

                    novaConta.selecionarOpercao(novaConta, digitar);
                }

            } else {
                System.out.println("Conta não aberta.");
            }
        }
    }
}