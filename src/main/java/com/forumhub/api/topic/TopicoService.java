package com.forumhub.api.topic;

import com.forumhub.api.security.UserModel;
import com.forumhub.api.security.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    private final TopicoRepository repository;
    private final UserRepository userRepository;

    public TopicoService(TopicoRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Topico createTopic(Topico topico) {
        boolean exists = repository.existsByTituloAndMensagemIgnoreCase(
                topico.getTitulo(),
                topico.getMensagem()
        );
        String user = SecurityContextHolder.getContext().getAuthentication().getName();
        UserModel model = userRepository.findUserModelByUsername(user).orElseThrow(() -> new UsernameNotFoundException("NOT FOUND"));
        topico.setAutorId(model);
        if (!exists) return repository.save(topico);
        throw new RuntimeException("Already exists");
    }

    public Page<Topico> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Topico findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("NOT FOUND"));
    }

    @Transactional
    public Topico updateById(Long id, TopicoRequest request) {
        Topico optionalTopic = repository.findById(id).orElseThrow(() -> new RuntimeException("NOT FOUND"));
        TopicoMapper.updateTopic(optionalTopic, request);
        return repository.save(optionalTopic);
    }

    @Transactional
    public void deleteById(Long id) {
        repository.getReferenceById(id);
        repository.deleteById(id);
    }
}
