package com.forumhub.api.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoRequest(@NotBlank String titulo,
                            @NotBlank String mensagem,
                            @NotBlank String curso,
                            @NotBlank String status
                            ){
}
