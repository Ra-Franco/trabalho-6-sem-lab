package com.trabalho.to_do.repository;

import com.trabalho.to_do.model.entities.Tarefa;
import com.trabalho.to_do.model.enums.TarefaStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TarefaRepository extends JpaRepository<Tarefa,Long> {
    @Query("update Tarefa t set t.status = :status where t.id = :id")
    @Modifying
    @Transactional
    void changeTarefaStatus(@Param("id") Long id,@Param("status") TarefaStatus status);
}
