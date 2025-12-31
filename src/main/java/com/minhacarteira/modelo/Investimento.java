package com.minhacarteira.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Investimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "O nome do ativo é obrigatório")
    private String nomeDoAtivo; // ex: PETR4

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull(message = "O tipo da operação é obrigatório")
    private TipoOperacao tipo;

    @Column(nullable = false)
    @NotNull(message = "A quantidade é obrigatória")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    private Integer quantidade;

    @Column(nullable = false)
    @NotNull(message = "O valor unitário é obrigatório")
    @Positive(message = "O valor unitário deve ser positivo")
    private BigDecimal valorUnitario;

    @Column(nullable = false)
    @NotNull(message = "A data da operação é obrigatória")
    @PastOrPresent(message = "A data não pode ser futura")
    private LocalDate dataDaOperacao;
}
