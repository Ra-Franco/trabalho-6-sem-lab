package com.trabalho.to_do.model.entities;

import com.trabalho.to_do.model.enums.TarefaStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Entity
@Table(name = "tarefas")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public Long id;
    @Column(name = "nome", nullable = false)
    public String nome;
    @Column(name = "descricao", nullable = false)
    public String descricao;
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.ORDINAL)
    public TarefaStatus status;
    @Column(name = "observacoes")
    public String observacoes;
    @Column(name = "data_criacao", updatable = false)
    @CreatedDate
    public LocalDateTime dataCriacao;
    @Column(name = "data_atualizacao")
    @LastModifiedDate
    public LocalDateTime dataAtualizacao;
}
