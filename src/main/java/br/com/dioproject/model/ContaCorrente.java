package br.com.dioproject.model;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ContaCorrente extends Conta {
    private static final double TAXA_SAQUE = 2.50;

    public ContaCorrente(double saldoInicial) {
        super("Conta Corrente", saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double valorTotal = valor + TAXA_SAQUE;
        log.info("💳 Saque em {}: R${} + taxa R${}", tipoConta, valor, TAXA_SAQUE);
        saldo -= valorTotal;
        log.info("✅ Saque realizado! Saldo atual: R${}", saldo);
    }
}