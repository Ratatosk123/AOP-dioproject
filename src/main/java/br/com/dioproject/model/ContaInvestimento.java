package br.com.dioproject.model;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ContaInvestimento extends Conta {
    private static final double TAXA_ADMINISTRACAO = 0.01; // 1%

    public ContaInvestimento(double saldoInicial) {
        super("Conta Investimento", saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double taxa = valor * TAXA_ADMINISTRACAO;
        double valorTotal = valor + taxa;

        log.info("📈 Saque em {}: R${} + taxa R${}", tipoConta, valor, taxa);

        // Lógica específica da conta investimento
        saldo -= valorTotal;
        log.info("✅ Saque realizado! Saldo atual: R${}", saldo);
    }
}