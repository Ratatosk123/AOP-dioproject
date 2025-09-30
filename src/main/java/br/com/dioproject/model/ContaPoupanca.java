package br.com.dioproject.model;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ContaPoupanca extends Conta {

    public ContaPoupanca(double saldoInicial) {
        super("Conta Poupança", saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        log.info("💰 Saque em {}: R${}", tipoConta, valor);
        saldo -= valor;
        log.info("✅ Saque realizado! Saldo atual: R${}", saldo);
    }
}