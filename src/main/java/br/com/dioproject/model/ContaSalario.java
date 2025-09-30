package br.com.dioproject.model;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ContaSalario extends Conta {

    public ContaSalario(double saldoInicial) {
        super("Conta Salário", saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        log.info("💵 Saque em {}: R${}", tipoConta, valor);

        // Lógica específica da conta salário
        saldo -= valor;
        log.info("✅ Saque realizado! Saldo atual: R${}", saldo);
    }
}