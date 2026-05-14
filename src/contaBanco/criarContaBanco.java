package contaBanco;

import org.w3c.dom.ls.LSOutput;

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

    public void depositar(float valor) {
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

    public void sacar(float valor) {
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
}