package com.learning.jpql.entity;

import java.time.LocalDateTime;

import com.learning.jpql.entity.enumerators.Prioridade;
import com.learning.jpql.entity.enumerators.StatusChamado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@ToString 
@Entity 
public class Chamado 
{

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 150)
    private String titulo;

    @Column (nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column (nullable = false)
    @Enumerated (EnumType.STRING)
    private Prioridade prioridade;

    @Column (nullable = false)
    @Enumerated (EnumType.STRING)
    private StatusChamado status;

    @Column (nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime dataCriacao;

    @Column (columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime dataAtualizacao;

    @ManyToOne (optional = false)
    @JoinColumn (name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne 
    @JoinColumn (name = "tecnico_id")
    private Tecnico tecnico;

    @ManyToOne (optional = false)
    @JoinColumn (name = "categoria_id", nullable = false)
    private Categoria categoria;

    @ManyToOne (optional = false)
    @JoinColumn (name = "equipamento_id", nullable = false)
    private Equipamento equipamento;
}
