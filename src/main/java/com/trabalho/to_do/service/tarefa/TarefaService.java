package com.trabalho.to_do.service.tarefa;

import com.trabalho.to_do.model.entities.Tarefa;
import com.trabalho.to_do.model.enums.TarefaStatus;

public interface TarefaService {
    void createTarefa(Tarefa tarefa);
    void updateTarefa(Tarefa tarefa);
    void delete(Long id);
    void changeTarefaStatus(Long id, TarefaStatus tarefaStatus);
}
