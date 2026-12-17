package com.br.dev;

import com.br.dev.model.Agendamento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        boolean naoTemAgendado = true;

        List<Agendamento> agendamentosAprovados = new ArrayList<>();
        List<Agendamento> agendamentosPendentes = new ArrayList<>();

        agendamentosAprovados.add(new Agendamento(LocalDate.parse("2026-12-22"), LocalTime.parse("09:00")));
        agendamentosAprovados.add(new Agendamento(LocalDate.parse("2026-12-22"), LocalTime.parse("10:00")));
        agendamentosPendentes.add(new Agendamento(LocalDate.parse("2026-12-22"), LocalTime.parse("10:00")));
        agendamentosPendentes.add(new Agendamento(LocalDate.parse("2026-12-22"), LocalTime.parse("09:00")));

        System.out.println("Pendentes: " + agendamentosPendentes);

        for (int i = 0; i < agendamentosPendentes.size(); i++) {
            for (int j = 0; j < agendamentosAprovados.size(); j++) {
                if (!agendamentosPendentes.isEmpty()) {
                    if (agendamentosPendentes.get(i).getData().equals(agendamentosAprovados.get(j).getData()) &&
                            agendamentosPendentes.get(i).getHorario().equals(agendamentosAprovados.get(j).getHorario())) {

                        System.out.println("Agendamento " + agendamentosPendentes.get(i) + " recusado por ja ter outro nesse mesmo hórario");
                        naoTemAgendado = false;
                    }
                }
            }
            if(naoTemAgendado) {
                agendamentosAprovados.add(agendamentosPendentes.get(i));
            }
        }
        agendamentosPendentes.clear();

        System.out.println("Aprovados: " + agendamentosAprovados);
        System.out.println("Pendentes: " + agendamentosPendentes);
    }
}