package com.minhacarteira.dto;

import java.math.BigDecimal;

public record ResumoCarteiraDTO(BigDecimal totalInvestido, BigDecimal totalCompras, BigDecimal totalVendas) {
}
