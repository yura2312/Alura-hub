package com.forumhub.api.topic;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topic")
public class Controller {

    private final TopicoService service;

    public Controller(TopicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TopicoResponse> postTopico(@Valid @RequestBody TopicoRequest request) {
        Topico topic = service.createTopic(TopicoMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(new TopicoResponse(topic));
    }

    @GetMapping
    public PagedModel<TopicoResponse> getTopics(
            @PageableDefault(direction = Sort.Direction.DESC, sort = "dataCriacao", size = 10)
            Pageable pageable) {
        Page<Topico> all = service.findAll(pageable);
        Page<TopicoResponse> map = all.map(TopicoResponse::new);
        return new PagedModel<>(map);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> getTopicById(@PathVariable Long id) {
        Topico byId = service.findById(id);
        return ResponseEntity.ok().body(new TopicoResponse(byId));
    }
    //TODO: Rest Controller Advice

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> updateTopicById(@PathVariable Long id, @RequestBody TopicoRequest request) {
        Topico topico = service.updateById(id, request);
        return ResponseEntity.ok().body(new TopicoResponse(topico));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteString(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

