package contaBanco;

import java.util.Scanner;

public class escolhaTipoConta {

    public void escolherTipo(criarContaBanco novaConta) {

        Scanner tipoConta = new Scanner(System.in);

        System.out.print("Você quer uma conta corrente (cc) ou conta poupança (cp)? (Por favor colocar somente as siglas): ");
        String tipo_conta = tipoConta.next().toLowerCase();

        switch (tipo_conta) {
            case "cc":
                novaConta.abrirConta("cc");

                System.out.println("\nParabéns, você abriu sua conta corrente!\n");
                System.out.println("Número da conta: " + novaConta.getNumConta());
                System.out.println("E como incentivo, lhe daremos R$50,00.");
                System.out.printf("Saldo atual: R$ %.2f%n", novaConta.getSaldo());
                break;

            case "cp":
                novaConta.abrirConta("cp");

                System.out.println("\nParabéns, você abriu sua conta poupança!\n");
                System.out.println("Número da conta: " + novaConta.getNumConta());
                System.out.println("E como incentivo, lhe daremos R$150,00.");
                System.out.printf("Saldo atual: R$ %.2f%n", novaConta.getSaldo());
                break;

            default:
                System.out.println("Valor inválido.");
                break;
        }
    }
}