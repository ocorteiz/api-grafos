package com.ocorteiz.grafos.controller;

import com.ocorteiz.grafos.model.Grafo;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class RedeController {

    private final Grafo grafo;

    public RedeController(Grafo grafo) {
        this.grafo = grafo;
    }

    @PostMapping("/pessoas")
    public void adicionarPessoa(@RequestBody Map<String, String> payload) {
        grafo.adicionarPessoa(payload.get("nome"));
    }

    @DeleteMapping("/pessoas/{nome}")
    public void removerPessoa(@PathVariable String nome) {
        grafo.removerPessoa(nome);
    }

    @GetMapping("/grafo")
    public Map<String, List<String>> obterGrafo() {
        return grafo.getAdjacencia();
    }

    @PostMapping("/amizades")
    public void criarAmizade(@RequestBody Map<String, String> payload) {
        grafo.adicionarAmizade(payload.get("pessoa1"), payload.get("pessoa2"));
    }

    @DeleteMapping("/amizades")
    public void removerAmizade(@RequestParam String p1, @RequestParam String p2) {
        grafo.removerAmizade(p1, p2);
    }

    @GetMapping("/bfs/{inicio}")
    public List<String> executarBFS(@PathVariable String inicio) {
        return grafo.bfs(inicio);
    }

    @GetMapping("/dfs/{inicio}")
    public List<String> executarDFS(@PathVariable String inicio) {
        return grafo.dfs(inicio);
    }

    @GetMapping("/sugestoes/{nome}")
    public List<String> obterSugestoes(@PathVariable String nome) {
        return grafo.sugerirAmigos(nome);
    }
}