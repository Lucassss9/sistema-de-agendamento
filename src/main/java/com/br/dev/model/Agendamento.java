package com.br.dev.model;


import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {
    private LocalDate data;
    private LocalTime horario;

    public Agendamento(LocalDate data, LocalTime horario) {
        this.data = data;
        this.horario = horario;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    @Override
    public String toString() {
        return "Agendamento - " +
                "Data: " + data +
                " | Horario: " + horario;
    }
}
