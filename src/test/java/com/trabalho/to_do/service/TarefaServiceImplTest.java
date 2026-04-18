package com.trabalho.to_do.service;

import com.trabalho.to_do.model.enums.TarefaStatus;
import com.trabalho.to_do.repository.TarefaRepository;
import com.trabalho.to_do.service.tarefa.impl.TarefaServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.mockito.Mockito.times;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@ActiveProfiles("test")
public class TarefaServiceImplTest {

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private TarefaServiceImpl tarefaService;

    @Test
    public void deveAlterarStatusDaTarefa() {
        Long id = 1L;
        TarefaStatus novoStatus = TarefaStatus.DONE;

        tarefaService.changeTarefaStatus(id, novoStatus);
    }
}
