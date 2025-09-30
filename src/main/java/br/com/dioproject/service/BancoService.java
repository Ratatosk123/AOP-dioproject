package br.com.dioproject.service;

import br.com.dioproject.model.*;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BancoService {

    public void executarDemonstracaoConformeDocumentacao() {
        log.info("\n" + "🏦".repeat(50));
        log.info("SISTEMA BANCÁRIO - PARADIGMA OO + AOP");
        log.info("CONFORME DOCUMENTAÇÃO DO DESAFIO");
        log.info("🏦".repeat(50) + "\n");

        // Crie as contas diretamente (Spring AOP vai interceptar)
        Conta corrente = new ContaCorrente(1000.0);
        Conta poupanca = new ContaPoupanca(500.0);
        Conta salario = new ContaSalario(300.0);
        Conta investimento = new ContaInvestimento(2000.0);

        // TESTE 1: Saques com saldo suficiente
        log.info("\n✅ TESTE 1: Saques com saldo suficiente");
        executarSaque(corrente, 200.0, "Corrente com saldo suficiente");
        executarSaque(poupanca, 100.0, "Poupança com saldo suficiente");

        // TESTE 2: Saques com saldo insuficiente
        log.info("\n❌ TESTE 2: Saques com saldo insuficiente");
        executarSaque(salario, 400.0, "Salário com saldo insuficiente");
        executarSaque(investimento, 3000.0, "Investimento com saldo insuficiente");

        log.info("\n🎯 DEMONSTRAÇÃO CONCLUÍDA CONFORME DOCUMENTAÇÃO!");
    }

    private void executarSaque(Conta conta, double valor, String descricao) {
        log.info("\n--- {} ---", descricao);
        try {
            conta.sacar(valor);
            log.info("💰 Operação realizada com sucesso!");
        } catch (Exception e) {
            log.error("🚫 Operação bloqueada: {}", e.getMessage());
        }
    }
}