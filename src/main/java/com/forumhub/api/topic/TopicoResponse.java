package com.forumhub.api.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoResponse(
        @NotBlank String titulo,
        @NotBlank String mensagem,
        @NotBlank String curso,
        @NotBlank String status,
        @NotNull Long authorId
) {
    public TopicoResponse(Topico topico) {
        this(
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getCurso(),
                topico.getStatus(),
                topico.getAutorId().getId()
        );
    }
}
