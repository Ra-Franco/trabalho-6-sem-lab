package com.trabalho.to_do.service.tarefa.impl;

import com.trabalho.to_do.model.entities.Tarefa;
import com.trabalho.to_do.model.enums.TarefaStatus;
import com.trabalho.to_do.repository.TarefaRepository;
import com.trabalho.to_do.service.tarefa.TarefaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TarefaServiceImpl implements TarefaService {

    private TarefaRepository tarefaRepository;

    public TarefaServiceImpl(TarefaRepository tarefaRepository) {
        super();
        this.tarefaRepository = tarefaRepository;
    }

    @Override
    @Transactional
    public void createTarefa(Tarefa tarefa) {
        tarefaRepository.save(tarefa);
    }

    @Override
    @Transactional
    public void updateTarefa(Tarefa tarefa) {
        tarefaRepository.save(tarefa);
    }

    @Override
    public void delete(Long id) {
        tarefaRepository.deleteById(id);
    }

    @Override
    public void changeTarefaStatus(Long id, TarefaStatus tarefaStatus) {
        tarefaRepository.changeTarefaStatus(id, tarefaStatus);
    }
}
