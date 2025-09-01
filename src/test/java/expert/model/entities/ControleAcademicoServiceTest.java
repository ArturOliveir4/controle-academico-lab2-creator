package expert.model.entities;

import java.time.LocalTime;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import expert.model.services.ControleAcademicoService;

public class ControleAcademicoServiceTest {

    private ControleAcademicoService controle;
    private Aluno artur, davi;
    private Professor sabrina, dunfray;
    private Disciplina map, bd;

    @Before
    public void setUp() {
        controle = new ControleAcademicoService();

        artur = controle.criarAluno("Artur");
        davi = controle.criarAluno("Davi");

        sabrina = controle.criarProfessor("Sabrina");
        dunfray = controle.criarProfessor("Dunfray");

        map = controle.criarDisciplina("Métodos Avançados de Programação", "Segunda", LocalTime.of(7, 0), LocalTime.of(9, 0));
        bd = controle.criarDisciplina("Banco de Dados", "Terça", LocalTime.of(11, 0), LocalTime.of(13, 0));
    }

    @Test
    public void deveCriarAlunoPeloControle(){
        Aluno novoAluno = controle.criarAluno("Lucas");
        assertEquals("Lucas", novoAluno.getNome());
    }

    @Test
    public void deveCriarProfessorPeloControle(){
        Professor novoProfessor = controle.criarProfessor("Maria");
        assertEquals("Maria", novoProfessor.getNome());
    }

    @Test
    public void deveCriarDisciplinaPeloControle(){
        Disciplina novaDisciplina = controle.criarDisciplina("Algoritmos", "Quarta", LocalTime.of(8, 0), LocalTime.of(10, 0));
        assertEquals("Algoritmos", novaDisciplina.getNome());
        assertEquals("Quarta", novaDisciplina.getHorario().getDia());
        assertEquals(LocalTime.of(8, 0), novaDisciplina.getHorario().getHoraInicio());
        assertEquals(LocalTime.of(10, 0), novaDisciplina.getHorario().getHoraFim());
    }

    @Test
    public void deveMatricularAlunoEmDisciplina(){
        controle.matricularAluno(davi, bd);
        controle.matricularAluno(artur, map);

        List<Aluno> alunosBD = controle.alunosDisciplina(bd);
        assertTrue(alunosBD.contains(davi));

        List<Disciplina> disciplinasArtur = controle.disciplinasAluno(artur);
        assertTrue(disciplinasArtur.contains(map));
    }

    @Test
    public void deveAtribuirProfessorADisciplina(){
        controle.atribuirProfessor(sabrina, map);
        controle.atribuirProfessor(dunfray, bd);

        List<Disciplina> disciplinasSabrina = controle.disciplinasProfessor(sabrina);
        assertTrue(disciplinasSabrina.contains(map));

        List<Horario> horariosDunfray = controle.horariosProfessor(dunfray);
        assertEquals(1, horariosDunfray.size());
        assertEquals(bd.getHorario(), horariosDunfray.get(0));
    }

    @Test
    public void deveListarDisciplinasDeAluno(){
        controle.matricularAluno(artur, map);
        controle.matricularAluno(artur, bd);

        List<Disciplina> disciplinas = controle.disciplinasAluno(artur);
        assertTrue(disciplinas.contains(map));
        assertTrue(disciplinas.contains(bd));
    }

    @Test
    public void deveListarAlunosDeDisciplina(){
        controle.matricularAluno(davi, bd);
        controle.matricularAluno(artur, bd);

        List<Aluno> alunos = controle.alunosDisciplina(bd);
        assertTrue(alunos.contains(davi));
        assertTrue(alunos.contains(artur));
    }

    @Test
    public void deveListarDisciplinasDeProfessor(){
        controle.atribuirProfessor(sabrina, map);
        controle.atribuirProfessor(sabrina, bd);

        List<Disciplina> disciplinas = controle.disciplinasProfessor(sabrina);
        assertTrue(disciplinas.contains(map));
        assertTrue(disciplinas.contains(bd));
    }

    @Test
    public void deveListarHorariosDeProfessor(){
        controle.atribuirProfessor(sabrina, map);

        List<Horario> horarios = controle.horariosProfessor(sabrina);
        assertEquals(1, horarios.size());
        assertEquals(map.getHorario(), horarios.get(0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveFalharAoMatricularAlunoNull(){
        controle.matricularAluno(null, map);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveFalharAoMatricularDisciplinaNull(){
        controle.matricularAluno(artur, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveFalharAoAtribuirProfessorNull(){
        controle.atribuirProfessor(null, map);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveFalharAoAtribuirDisciplinaNull(){
        controle.atribuirProfessor(sabrina, null);
    }
}
