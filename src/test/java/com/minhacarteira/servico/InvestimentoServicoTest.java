package com.minhacarteira.servico;

import com.minhacarteira.dto.ResumoCarteiraDTO;
import com.minhacarteira.modelo.Investimento;
import com.minhacarteira.modelo.TipoOperacao;
import com.minhacarteira.repositorio.InvestimentoRepositorio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class InvestimentoServicoTest {

    @Mock
    private InvestimentoRepositorio repositorio;

    @InjectMocks
    private InvestimentoServico servico;

    @Test
    @DisplayName("Deve calcular resumo corretamente com compras e vendas")
    void deveCalcularResumoCorretamente() {
        // Cenário (Arrange)
        Investimento compra1 = new Investimento();
        compra1.setTipo(TipoOperacao.COMPRA);
        compra1.setQuantidade(10);
        compra1.setValorUnitario(new BigDecimal("100.00")); // Total 1000

        Investimento compra2 = new Investimento();
        compra2.setTipo(TipoOperacao.COMPRA);
        compra2.setQuantidade(5);
        compra2.setValorUnitario(new BigDecimal("50.00")); // Total 250

        Investimento venda1 = new Investimento();
        venda1.setTipo(TipoOperacao.VENDA);
        venda1.setQuantidade(2);
        venda1.setValorUnitario(new BigDecimal("200.00")); // Total 400

        List<Investimento> listaSimulada = Arrays.asList(compra1, compra2, venda1);

        Mockito.when(repositorio.findAll()).thenReturn(listaSimulada);

        // Ação (Act)
        ResumoCarteiraDTO resumo = servico.obterResumo();

        // Verificação (Assert)
        // Compras: 1000 + 250 = 1250
        // Vendas: 400
        // Liquido: 1250 - 400 = 850

        Assertions.assertEquals(new BigDecimal("1250.00"), resumo.totalCompras());
        Assertions.assertEquals(new BigDecimal("400.00"), resumo.totalVendas());
        Assertions.assertEquals(new BigDecimal("850.00"), resumo.totalInvestido());
    }
}
