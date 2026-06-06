package com.clinica.dominio.modelo;

import com.clinica.dominio.excecao.VeterinarioIndisponivelException;

public class Veterinario {
    private final Long id;
    private final String nome;
    private final String crmv;
    private final String especialidade;
    private SituacaoVeterinario situacao;

    public Veterinario(Long id, String nome, String crmv, String especialidade) {
        this.id = id;
        this.nome = nome;
        this.crmv = crmv;
        this.especialidade = especialidade;
        this.situacao = SituacaoVeterinario.DISPONIVEL;
    }

    public boolean estaDisponivel() {
        return this.situacao == SituacaoVeterinario.DISPONIVEL;
    }

    public void ocupar() {
        if (!estaDisponivel()) {
            throw new VeterinarioIndisponivelException("O veterinário " + nome + " não está disponível.");
        }
        this.situacao = SituacaoVeterinario.OCUPADO;
    }

    public void liberar() {
        this.situacao = SituacaoVeterinario.DISPONIVEL;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCrmv() {
        return crmv;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public SituacaoVeterinario getSituacao() {
        return situacao;
    }
}