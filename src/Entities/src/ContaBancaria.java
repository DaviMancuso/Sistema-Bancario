import java.util.Scanner;

public class ContaBancaria {
    // ATRIBUTOS
    private String titular; // NOME DO CLIENTE
    private Integer numeroConta; // Identificador da conta
    private double saldo; // Saldo atual da conta


    public ContaBancaria(String t, int nc) {
        this.saldo = 0; // Saldo Inicial
        this.titular = t;
        this.numeroConta = nc;

    }

    //GETTERS
    public String getTitular() {
        return this.titular;

    }
    public Integer getNumeroConta() {
        return this.numeroConta;
    }

    public Double getSaldo() {
        return this.saldo;

    }

    // SETTERS
    public String setTitular(String t) {
        this.titular = t;
        return t;
    }


    // ERROS DEPOSITAR E SACAR

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("[ERRO] Valor inválido para depósito.");
            return;
        }

        this.saldo += valor;

        if (valor % 1 == 0) {
            System.out.printf("Depósito de R$ %.0f realizado!\n", valor);
        } else {
            System.out.printf("Depósito de R$ %.2f realizado!\n", valor);
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("[ERRO] Saque inválido.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("[ERRO] Saldo insuficiente.");
            return;
        }

        this.saldo -= valor;

        if (valor % 1 == 0) {
            System.out.printf("Saque de R$ %.0f realizado!\n", valor);
        } else {
            System.out.printf("Saque de R$ %.2f realizado!\n", valor);
        }
    }


    public void status() {
        System.out.println("--- INFORMAÇÕES DA CONTA ---");
        System.out.println("Titular: " + this.getTitular());
        System.out.println("Número da conta: " + this.getNumeroConta());


        // Verifica se o saldo é inteiro ou decimal
        if (this.saldo % 1 == 0) {
            System.out.printf("Saldo: R$ %.0f\n", this.saldo);
        } else {
            System.out.printf("Saldo: R$ %.2f\n", this.saldo);
        }

        System.out.println("***********");
    }

    public void vb() {
        System.out.println("--- SALDO ATUAL ---");
        if (this.saldo % 1 == 0) {
            System.out.printf("Saldo: R$ %.0f\n", this.saldo);
        } else {
            System.out.printf("Saldo: R$ %.2f\n", this.saldo);
        }
        System.out.println("***********");
    }
}


