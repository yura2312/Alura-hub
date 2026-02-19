package com.forumhub.api.topic;

public class TopicoMapper {

    public static Topico toEntity(TopicoRequest topicoRequest) {
        return Topico.builder()
                .curso(topicoRequest.curso())
                .mensagem(topicoRequest.mensagem())
                .status(topicoRequest.status())
                .titulo(topicoRequest.titulo())
                .build();
    }

    public static void updateTopic(Topico topico,TopicoRequest request) {
        topico.setStatus(request.status());
        topico.setCurso(request.curso());
        topico.setTitulo(request.titulo());
        topico.setMensagem(request.mensagem());
    }

}
