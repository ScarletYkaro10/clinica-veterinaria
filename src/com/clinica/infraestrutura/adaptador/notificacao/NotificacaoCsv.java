package com.clinica.infraestrutura.adaptador.notificacao;

import com.clinica.dominio.modelo.Animal;
import com.clinica.dominio.modelo.Consulta;
import com.clinica.dominio.porta.saida.PortaNotificacaoTutor;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class NotificacaoCsv implements PortaNotificacaoTutor {
    private final String caminhoArquivo;

    public NotificacaoCsv(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    @Override
    public void notificarAgendamento(String tutor, Animal animal, Consulta consulta) {
        String linha = LocalDateTime.now() + ",AGENDAMENTO," + tutor + "," + animal.getNome() + "," +
                consulta.getVeterinario().getNome() + "," + consulta.getData() + "T" + consulta.getHora();
        escrever(linha);
    }

    @Override
    public void notificarCancelamento(String tutor, Animal animal, String motivo) {
        String linha = LocalDateTime.now() + ",CANCELAMENTO," + tutor + "," + animal.getNome() + ",,," + motivo;
        escrever(linha);
    }

    private void escrever(String linha) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(caminhoArquivo, true))) {
            pw.println(linha);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}