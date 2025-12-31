package com.minhacarteira.servico;

import com.minhacarteira.dto.ResumoCarteiraDTO;
import com.minhacarteira.modelo.Investimento;
import com.minhacarteira.modelo.TipoOperacao;
import com.minhacarteira.repositorio.InvestimentoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InvestimentoServico {

    @Autowired
    private InvestimentoRepositorio repositorio;

    public Investimento salvar(Investimento investimento) {
        return repositorio.save(investimento);
    }

    public List<Investimento> listarTodos() {
        return repositorio.findAll();
    }

    public ResumoCarteiraDTO obterResumo() {
        List<Investimento> investimentos = repositorio.findAll();

        BigDecimal totalCompras = investimentos.stream()
                .filter(i -> i.getTipo() == TipoOperacao.COMPRA)
                .map(i -> i.getValorUnitario().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalVendas = investimentos.stream()
                .filter(i -> i.getTipo() == TipoOperacao.VENDA)
                .map(i -> i.getValorUnitario().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // O saldo investido atual seria compras - vendas (simplificado) ou apenas o
        // total de ativos.
        // Como o pedido pede "Valor Total Investido", vamos assumir que é o valor atual
        // dos ativos (somatória de compras não realizadas, mas aqui simplificamos)
        // Ou o saldo líquido: Compras - Vendas.
        // Vamos considerar Saldo Total = Compras - Vendas para simplificação de
        // portfólio.

        BigDecimal saldoTotal = totalCompras.subtract(totalVendas);

        return new ResumoCarteiraDTO(saldoTotal, totalCompras, totalVendas);
    }

    public List<String> listarAtivosUnicos() {
        return repositorio.buscarAtivosUnicos();
    }
}
