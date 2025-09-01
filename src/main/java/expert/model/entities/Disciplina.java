package expert.model.entities;

import java.time.LocalTime;

public class Disciplina {

    private String nome;
    private Horario horario;

    public Disciplina(String nome, Horario horario) {
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome da disciplina não pode ser null ou vazio");
        }
        if(horario == null){
            throw new IllegalArgumentException("Horario não pode ser null");
        }
        this.nome = nome;
        this.horario = horario;
    }

    public Disciplina(String nome, String dia, LocalTime horaInicio, LocalTime horaFim) {
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome da disciplina não pode ser null ou vazio");
        }
        if(dia == null || horaInicio == null || horaFim == null){
            throw new IllegalArgumentException("Dia ou horários não podem ser null");
        }
        if(horaFim.isBefore(horaInicio)){
            throw new IllegalArgumentException("Hora de fim não pode ser antes da hora de início");
        }

        this.nome = nome;
        this.horario = new Horario(dia, horaInicio, horaFim);
    }

    public String getNome() {
        return nome;
    }

    public Horario getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return nome;
    }

}