package com.forumhub.api.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndMensagemIgnoreCase(String titulo, String messagem);

    @Override
    Page<Topico> findAll(Pageable pageable);
}
