package expert.application;

import java.time.LocalTime;

import expert.model.services.ControleAcademicoService;

public class Program {
    public static void main(String[] args) {

        ControleAcademicoService controle = new ControleAcademicoService();

        controle.criarAluno("Artur");
        controle.criarAluno("Davi");

        controle.criarProfessor("Sabrina");
        controle.criarProfessor("Dunfray");

        controle.criarDisciplina("Métodos Avançados de Programação", "Segunda", LocalTime.of(7, 0), LocalTime.of(9, 0));
        controle.criarDisciplina("Engenharia de Software", "Segunda", LocalTime.of(9, 0), LocalTime.of(11, 0));
        controle.criarDisciplina("Redes de Computadores", "Segunda", LocalTime.of(11, 0), LocalTime.of(13, 0));
        controle.criarDisciplina("Probabilidade e Estatística II", "Terça", LocalTime.of(9, 0), LocalTime.of(11, 0));
        controle.criarDisciplina("Banco de Dados", "Terça", LocalTime.of(11, 0), LocalTime.of(13, 0));
        controle.criarDisciplina("Paradigmas de Programação", "Quarta", LocalTime.of(7, 0), LocalTime.of(9, 0));
        controle.criarDisciplina("Técnica e Análise de Algoritmos", "Quarta", LocalTime.of(11, 0), LocalTime.of(13, 0));

        
        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Engenharia de Software")
        );
        
        controle.matricularAluno(
            controle.getAlunoPorNome("Davi"),
            controle.getDisciplinaPorNome("Engenharia de Software")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Davi"),
            controle.getDisciplinaPorNome("Redes de Computadores")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Davi"),
            controle.getDisciplinaPorNome("Banco de Dados")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Davi"),
            controle.getDisciplinaPorNome("Paradigmas de Programação")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Métodos Avançados de Programação")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Engenharia de Software")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Probabilidade e Estatística II")
        );

        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Banco de Dados")
        );
        
        controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Paradigmas de Programação")
        );
        
         controle.matricularAluno(
            controle.getAlunoPorNome("Artur"),
            controle.getDisciplinaPorNome("Técnica e Análise de Algoritmos")
        );


        controle.atribuirProfessor(
            controle.getProfessorPorNome("Sabrina"),
            controle.getDisciplinaPorNome("Métodos Avançados de Programação")
        );

        controle.atribuirProfessor(
            controle.getProfessorPorNome("Sabrina"),
            controle.getDisciplinaPorNome("Engenharia de Software")
        );

        controle.atribuirProfessor(
            controle.getProfessorPorNome("Sabrina"),
            controle.getDisciplinaPorNome("Banco de Dados")
        );

         controle.atribuirProfessor(
            controle.getProfessorPorNome("Sabrina"),
            controle.getDisciplinaPorNome("Paradigmas de Programação")
        );

        controle.atribuirProfessor(
            controle.getProfessorPorNome("Dunfray"),
            controle.getDisciplinaPorNome("Redes de Computadores")
        );

        controle.atribuirProfessor(
            controle.getProfessorPorNome("Dunfray"),
            controle.getDisciplinaPorNome("Probabilidade e Estatística II")
        );

        controle.atribuirProfessor(
            controle.getProfessorPorNome("Dunfray"),
            controle.getDisciplinaPorNome("Técnica e Análise de Algoritmos")
        );


        System.out.println("Disciplinas por professor:");
        System.out.println(controle.disciplinasProfessor(controle.getProfessorPorNome("Sabrina")));
        System.out.println(controle.disciplinasProfessor(controle.getProfessorPorNome("Dunfray")));

        System.out.println("\nHorários por professor:");
         System.out.println(controle.horariosProfessor(controle.getProfessorPorNome("Sabrina")));
        System.out.println(controle.horariosProfessor(controle.getProfessorPorNome("Dunfray")));

        System.out.println("\nAlunos por disciplina:");
        System.out.println(controle.alunosDisciplina(controle.getDisciplinaPorNome("Métodos Avançados de Programação")));
        System.out.println(controle.alunosDisciplina(controle.getDisciplinaPorNome("Técnica e Análise de Algoritmos")));

        System.out.println("\nDisciplinas por aluno:");
        System.out.println(controle.disciplinasAluno(controle.getAlunoPorNome("Artur")));
         System.out.println(controle.disciplinasAluno(controle.getAlunoPorNome("Davi")));

        System.out.println("\nHorários por aluno:");
        System.out.println(controle.horariosAluno(controle.getAlunoPorNome("Artur")));
        System.out.println(controle.horariosAluno(controle.getAlunoPorNome("Davi")));

        System.out.println("\nNúmero de alunos por disciplina:");
        System.out.println(controle.numeroAlunosDisciplina(controle.getDisciplinaPorNome("Métodos Avançados de Programação")));
        System.out.println(controle.numeroAlunosDisciplina(controle.getDisciplinaPorNome("Técnica e Análise de Algoritmos")));
        
    }
}