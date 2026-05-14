package contaBanco;

import java.util.Scanner;

public class contaBanco {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        criarContaBanco c1 = new criarContaBanco();

        System.out.print("\nVocê deseja abrir uma conta [S/N]: ");
        String resp = t.next().toLowerCase();

        if (resp.equals("s")) {
            escolhaTipoConta escolha = new escolhaTipoConta();
            escolha.escolherTipo(c1);

            if (c1.isStatus()) {
                System.out.println("\nTipo de conta: " + c1.getTipo());
                System.out.println("Número da conta: " + c1.getNumConta());
                System.out.printf("Saldo atual: R$ %.2f%n", c1.getSaldo());
            }

        } else {
            System.out.println("Conta não aberta.");
        }

        t.close();

        System.out.println();
        c1.getDono();

        System.out.println();
        c1.pagarMensalidade();

        System.out.println();
        c1.fecharConta();

        System.out.println();
        c1.getSaldo();

        System.out.println();
        c1.sacar(130);

        System.out.println();
        c1.fecharConta();
    }
}