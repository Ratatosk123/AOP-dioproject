package br.com.dioproject.model;

import lombok.Data;

@Data
public abstract class Conta {
    protected String tipoConta;
    protected double saldo;

    // 🔥 CONSTRUTOR EXPLÍCITO (necessário)
    public Conta(String tipoConta, double saldoInicial) {
        this.tipoConta = tipoConta;
        this.saldo = saldoInicial;
    }

    public abstract void sacar(double valor);

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado. Saldo: R$" + saldo);
    }

    public boolean temSaldoSuficiente(double valor) {
        return saldo >= valor;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }
}