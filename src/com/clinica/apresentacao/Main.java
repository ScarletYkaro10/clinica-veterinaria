package com.clinica.apresentacao;

import com.clinica.dominio.modelo.*;
import com.clinica.dominio.porta.entrada.PortaAgendaConsulta;
import com.clinica.dominio.porta.saida.*;
import com.clinica.dominio.servico.ServicoAgendaConsulta;
import com.clinica.infraestrutura.adaptador.notificacao.NotificacaoConsole;
import com.clinica.infraestrutura.adaptador.notificacao.NotificacaoCsv;
import com.clinica.infraestrutura.adaptador.persistencia.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. e 2. Instanciando e populando os repositórios
        PortaAnimalRepositorio animais = new AnimalRepositorioMemoria();
        PortaVeterinarioRepositorio vets = new VeterinarioRepositorioMemoria();
        PortaConsultaRepositorio consultas = new ConsultaRepositorioMemoria();

        Animal thor = new Animal(1L, "Thor", "Cachorro", "Labrador", LocalDate.of(2020, 5, 10), "João Silva");
        Animal luna = new Animal(2L, "Luna", "Gato", "Siamês", LocalDate.of(2022, 8, 15), "Maria Souza");
        animais.salvar(thor);
        animais.salvar(luna);

        Veterinario draBeatriz = new Veterinario(1L, "Dra. Beatriz", "1234", "Clínica Geral");
        Veterinario drMarcos = new Veterinario(2L, "Dr. Marcos", "5678", "Ortopedia");
        vets.salvar(draBeatriz);
        vets.salvar(drMarcos);

        // 3. Composição com Console
        PortaNotificacaoTutor notifConsole = new NotificacaoConsole();
        PortaAgendaConsulta agendaConsole = new ServicoAgendaConsulta(animais, vets, consultas, notifConsole);

        System.out.println("--- Agendando com Console ---");
        Consulta c1 = agendaConsole.agendarConsulta(1L, 1L, LocalDate.of(2025, 7, 15), LocalTime.of(14, 30),
                TipoConsulta.ROTINA);

        // 4. Composição com CSV (Trocando Adaptador dinamicamente)
        PortaNotificacaoTutor notifCsv = new NotificacaoCsv("notificacoes.csv");
        PortaAgendaConsulta agendaCsv = new ServicoAgendaConsulta(animais, vets, consultas, notifCsv);

        System.out.println("\n--- Agendando com CSV (Olhe o arquivo gerado) ---");
        Consulta c2 = agendaCsv.agendarConsulta(2L, 2L, LocalDate.of(2025, 7, 16), LocalTime.of(10, 0),
                TipoConsulta.EMERGENCIA);

        // 5. Realizar a primeira consulta
        System.out.println("\n--- Realizando Consulta ---");
        agendaConsole.realizarConsulta(c1.getId(), "Exame de rotina sem alterações.");
        System.out.println(
                "[CONSULTA REALIZADA] Animal: " + c1.getAnimal().getNome() + " | Obs.: " + c1.getObservacoes());

        // 6. Cancelar a segunda consulta
        System.out.println("\n--- Cancelando Consulta ---");
        agendaConsole.cancelarConsulta(c2.getId());

        // 7. e 8. Exibir Histórico e Agenda
        System.out.println("\n=== Histórico de " + thor.getNome() + " ===");
        List<Consulta> histThor = agendaConsole.obterHistoricoAnimal(1L);
        histThor.forEach(c -> System.out.println(" Consulta #" + c.getId() + " — " + c.getData() + " " + c.getHora()
                + " | " + c.getTipo() + " | " + c.getSituacao()));

        System.out.println("\n=== Agenda de " + draBeatriz.getNome() + " ===");
        List<Consulta> agendaBeatriz = agendaConsole.obterAgendaVeterinario(1L);
        agendaBeatriz.forEach(c -> System.out.println(" Consulta #" + c.getId() + " — " + c.getData() + " "
                + c.getHora() + " | " + c.getTipo() + " | " + c.getSituacao()));
    }
}