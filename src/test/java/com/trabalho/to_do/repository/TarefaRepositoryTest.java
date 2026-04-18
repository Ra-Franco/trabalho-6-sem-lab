package com.trabalho.to_do.repository;

import com.trabalho.to_do.model.entities.Tarefa;
import com.trabalho.to_do.model.enums.TarefaStatus;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.LocalDateTime;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TarefaRepositoryTest {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private TestEntityManager testEntityManager;

    @Test
    public void createTarefa() {
        Tarefa tarefa = criarTarefa();
        Tarefa savedTarefa = testEntityManager.persist(tarefa);
        Assertions.assertThat(savedTarefa.getId()).isNotNull();
    }

    @Test
    public void changeTarefaStatus() {
        Tarefa tarefa = criarTarefa();
        Tarefa savedTarefa = testEntityManager.persist(tarefa);

        tarefaRepository.changeTarefaStatus(savedTarefa.getId(), TarefaStatus.DONE);
        testEntityManager.flush();
        testEntityManager.clear();

        Tarefa tarefaAtualizada = testEntityManager.find(Tarefa.class, savedTarefa.getId());
        Assertions.assertThat(tarefaAtualizada.getStatus()).isEqualTo(TarefaStatus.DONE);
    }

    public static Tarefa criarTarefa() {
        return Tarefa
                .builder()
                .nome("Implementar autenticação")
                .descricao("Adicionar JWT ao projeto")
                .status(TarefaStatus.UNDONE)
                .observacoes("Usar biblioteca spring-security")
                .dataCriacao(LocalDateTime.now())
                .build();
    }
}
