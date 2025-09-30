package br.com.dioproject.aspect;

import br.com.dioproject.model.Conta;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.JoinPoint;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.PostConstruct;

@Aspect
@Component
@Slf4j
public class VerificacaoSaldoAspect {

    @PostConstruct
    public void init() {
        log.info("✅ ASPECTO CARREGADO: VerificacaoSaldoAspect está ativo!");
    }

    /**
     * ASPECTO TRANSVERSAL: Verificação de saldo para TODAS as contas
     */
    @Before("execution(* br.com.dioproject.model.Conta.sacar(double)) && args(valor)")
    public void verificarSaldoAntesDoSaque(JoinPoint joinPoint, double valor) {
        Conta conta = (Conta) joinPoint.getTarget();

        log.info("🔍 [ASPECTO] Verificando saldo na {}...", conta.getTipoConta());
        log.info("🔍 [ASPECTO] Saldo atual: R${}, Valor solicitado: R${}", conta.getSaldo(), valor);

        if (conta.getSaldo() < valor) {
            String mensagemErro = String.format(
                    "SALDO INSUFICIENTE - Conta: %s, Saldo: R$%.2f, Valor solicitado: R$%.2f",
                    conta.getTipoConta(), conta.getSaldo(), valor
            );

            log.error("🚨 [ASPECTO] {}", mensagemErro);
            gerarLogErroDetalhado(mensagemErro, conta.getTipoConta());

            throw new RuntimeException("OPERACAO_RECUSADA: " + mensagemErro);
        }

        log.info("✅ [ASPECTO] Saldo suficiente na {}. Liberando saque de R${}",
                conta.getTipoConta(), valor);
    }

    private void gerarLogErroDetalhado(String mensagem, String tipoConta) {
        String timestamp = java.time.LocalDateTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );

        System.err.println("\n" + "═".repeat(70));
        System.err.println("📋 LOG DE ERRO DO SISTEMA BANCÁRIO");
        System.err.println("═".repeat(70));
        System.err.println("⏰ Data/Hora: " + timestamp);
        System.err.println("🏦 Tipo de Conta: " + tipoConta);
        System.err.println("❌ Erro: " + mensagem);
        System.err.println("═".repeat(70) + "\n");
    }
}