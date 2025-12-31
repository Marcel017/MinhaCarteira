package com.minhacarteira.controlador;

import com.minhacarteira.dto.ResumoCarteiraDTO;
import com.minhacarteira.modelo.Investimento;
import com.minhacarteira.servico.InvestimentoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investimentos")
@CrossOrigin(origins = "*") // Permitir acesso do frontend local se necessário
public class InvestimentoControlador {

    @Autowired
    private InvestimentoServico servico;

    @GetMapping
    public List<Investimento> listar() {
        return servico.listarTodos();
    }

    @PostMapping
    public Investimento criar(@RequestBody Investimento investimento) {
        return servico.salvar(investimento);
    }

    @GetMapping("/resumo")
    public ResumoCarteiraDTO obterResumo() {
        return servico.obterResumo();
    }

    @GetMapping("/ativos")
    public List<String> listarAtivos() {
        return servico.listarAtivosUnicos();
    }
}
