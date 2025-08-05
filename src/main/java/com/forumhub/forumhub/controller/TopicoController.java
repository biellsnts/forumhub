package com.forumhub.forumhub.controller;

import com.forumhub.forumhub.dto.TopicoRequestDTO;
import com.forumhub.forumhub.dto.TopicoResponseDTO;
import com.forumhub.forumhub.model.Topico;
import com.forumhub.forumhub.repository.CursoRepository;
import com.forumhub.forumhub.repository.TopicoRepository;
import com.forumhub.forumhub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoResponseDTO> cadastrar(
            @RequestBody @Valid TopicoRequestDTO dados,
            UriComponentsBuilder uriBuilder
    ) {
        if (topicoRepository.existsByTituloAndMensaje(dados.titulo(), dados.mensaje())) {
            throw new IllegalArgumentException("Já existe um tópico com este título e mensagem");
        }

        var autor = usuarioRepository.findById(dados.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor não encontrado"));

        var curso = cursoRepository.findById(dados.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));

        var topico = new Topico();
        topico.setTitulo(dados.titulo());
        topico.setMensaje(dados.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        topicoRepository.save(topico);

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicoResponseDTO(topico));
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listar(@PageableDefault(size = 10) Pageable paginacao) {
        var page = topicoRepository.findAll(paginacao).map(TopicoResponseDTO::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> detalhar(@PathVariable Long id) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        return ResponseEntity.ok(new TopicoResponseDTO(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid TopicoRequestDTO dados
    ) {
        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));

        var autor = usuarioRepository.findById(dados.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor não encontrado"));

        var curso = cursoRepository.findById(dados.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado"));

        topico.setTitulo(dados.titulo());
        topico.setMensaje(dados.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        return ResponseEntity.ok(new TopicoResponseDTO(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new IllegalArgumentException("Tópico não encontrado");
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}