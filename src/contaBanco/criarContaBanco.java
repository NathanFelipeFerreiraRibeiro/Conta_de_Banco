package contaBanco;

import java.util.Scanner;

public class criarContaBanco {

    private String numConta;
    private String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public criarContaBanco() {
        this.status = false;
        this.saldo = 0f;
    }

    public String getNumConta() {
        return numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void abrirConta(String tipo) {
        this.status = true;
        this.tipo = tipo;
        this.numConta = geradorNumeroConta.gerarNumeroConta();

        if (tipo.equalsIgnoreCase("cc")) {
            this.saldo = 50f;
        } else if (tipo.equalsIgnoreCase("cp")) {
            this.saldo = 150f;
        } else {
            System.out.println("Tipo de conta inválido.");
            this.status = false;
        }
    }

    public void fecharConta() {
        if (this.saldo > 0) {
            System.out.println("A conta não pode ser fechada, pois ainda possui saldo.");
        } else if (this.saldo < 0) {
            System.out.println("A conta não pode ser fechada, pois possui débito.");
        } else {
            this.status = false;
            System.out.println("Conta fechada com sucesso.");
        }
    }

    public void Depositar(float valor) {
        if (!this.status) {
            System.out.println("Não é possível depositar. A conta está fechada.");
            return;
        }

        if (valor <= 0) {
            System.out.println("O valor do depósito deve ser maior que zero.");
            return;
        }

        this.saldo += valor;
        System.out.printf("Depósito realizado. Saldo atual: %.2f%n", this.saldo);
    }

    public void Sacar(float valor) {
        if (!this.status) {
            System.out.println("Não é possível sacar. A conta está fechada.");
            return;
        }

        if (valor <= 0) {
            System.out.println("O valor do saque deve ser maior que zero.");
            return;
        }

        if (this.saldo < valor) {
            System.out.println("Saldo insuficiente.");
            return;
        }

        this.saldo -= valor;
        System.out.printf("Saque realizado. Saldo atual: %.2f%n", this.saldo);
    }

    public void pagarMensalidade() {
        if (!this.status) {
            System.out.println("Conta fechada. Não é possível cobrar mensalidade.");
            return;
        }

        float mensalidade;

        if (this.tipo.equalsIgnoreCase("cc")) {
            mensalidade = 12f;
        } else if (this.tipo.equalsIgnoreCase("cp")) {
            mensalidade = 20f;
        } else {
            System.out.println("Tipo de conta inválido.");
            return;
        }

        if (this.saldo < mensalidade) {
            System.out.println("Saldo insuficiente para pagar mensalidade.");
            return;
        }

        this.saldo -= mensalidade;
        System.out.printf("Mensalidade paga. Saldo atual: %.2f%n", this.saldo);
    }

    public void selecionarOpercao(criarContaBanco novaConta, Scanner digitar) {
        Scanner escolherOperacao = digitar;

        System.out.println("Qual o número da sua conta: ");
        String numeroDigitado = escolherOperacao.next();

        if (numeroDigitado.equals(novaConta.getNumConta())) {
            boolean operacao = true;

            do {
                System.out.println("\n---------------------------------------");
                System.out.println("| Escolha a OPERAÇÃO que deseja fazer |");
                System.out.println("---------------------------------------\n");

                System.out.println( "1 - DEPOSITAR\n" +
                        "2 - SACAR\n" +
                        "3 - PAGAR MENSALIDADE\n" +
                        "4 - FECHAR CONTA\n" +
                        "5 - ENCERRAR AÇÃO\n");

                System.out.print("Resposta: ");
                String selecionarAcao = escolherOperacao.next();

                switch (selecionarAcao) {
                    case "1":
                        System.out.println("Quanto deseja depositar senhor(a) " + novaConta.getDono() + ": R$");
                        float deposito = escolherOperacao.nextFloat();
                        novaConta.Depositar(deposito);
                        System.out.println();
                        break;

                    case "2":
                        System.out.println("Quanto deseja sacar senhor(a) " + novaConta.getDono() + ": R$");
                        float sacar = escolherOperacao.nextFloat();
                        novaConta.Sacar(sacar);
                        System.out.println();
                        break;

                    case "3":
                        novaConta.pagarMensalidade();
                        System.out.println();
                        break;

                    case "4":
                        novaConta.fecharConta();
                        System.out.println();
                        break;

                    case "5":
                        System.out.println("OPERAÇÃO ENCERRADA...");
                        operacao = false;
                        break;

                    default:
                        System.out.println( "Operação invalida!\n" +
                                "Selecione uma opreção que seja valida!");
                }
            } while (operacao);
        } else {
            System.out.println("Desculpe, mas essa conta não existe!");
        }
    }
}