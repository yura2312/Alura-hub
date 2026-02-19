package com.forumhub.api.topic;

import com.forumhub.api.security.UserModel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String titulo;

    @NotBlank(message = "Message is required")
    private String mensagem;

    @Column(name = "data_criacao", updatable = false, nullable = false)
    @CreationTimestamp
    private Instant dataCriacao;

    @NotBlank
    private String status;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private UserModel autorId;
    @NotBlank
    private String curso;
}
