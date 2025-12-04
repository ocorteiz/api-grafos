package com.ocorteiz.grafos.model;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class Grafo {

    private Map<String, List<String>> adjacencia = new HashMap<>();

    public boolean adicionarPessoa(String nome) {
        if (adjacencia.containsKey(nome)) return false;
        adjacencia.put(nome, new ArrayList<>());
        return true;
    }

    public void removerPessoa(String nome) {
        if (!adjacencia.containsKey(nome)) return;
        adjacencia.values().forEach(lista -> lista.remove(nome));
        adjacencia.remove(nome);
    }

    public Set<String> listarPessoas() {
        return adjacencia.keySet();
    }

    public boolean adicionarAmizade(String nome1, String nome2) {
        if (!adjacencia.containsKey(nome1) || !adjacencia.containsKey(nome2)) return false;

        List<String> amigos1 = adjacencia.get(nome1);
        List<String> amigos2 = adjacencia.get(nome2);

        if (!amigos1.contains(nome2)) amigos1.add(nome2);
        if (!amigos2.contains(nome1)) amigos2.add(nome1);

        return true;
    }

    public void removerAmizade(String nome1, String nome2) {
        if (adjacencia.containsKey(nome1)) adjacencia.get(nome1).remove(nome2);
        if (adjacencia.containsKey(nome2)) adjacencia.get(nome2).remove(nome1);
    }

    public Map<String, List<String>> getAdjacencia() {
        return adjacencia;
    }

    public List<String> bfs(String inicio) {
        List<String> visitados = new ArrayList<>();
        if (!adjacencia.containsKey(inicio)) return visitados;

        Queue<String> fila = new LinkedList<>();
        Set<String> marcados = new HashSet<>();

        fila.add(inicio);
        marcados.add(inicio);

        while (!fila.isEmpty()) {
            String atual = fila.poll();
            visitados.add(atual);

            for (String vizinho : adjacencia.get(atual)) {
                if (!marcados.contains(vizinho)) {
                    marcados.add(vizinho);
                    fila.add(vizinho);
                }
            }
        }
        return visitados;
    }

    public List<String> dfs(String inicio) {
        List<String> visitados = new ArrayList<>();
        if (!adjacencia.containsKey(inicio)) return visitados;

        Set<String> marcados = new HashSet<>();
        dfsRecursivo(inicio, marcados, visitados);
        return visitados;
    }

    private void dfsRecursivo(String atual, Set<String> marcados, List<String> visitados) {
        marcados.add(atual);
        visitados.add(atual);

        for (String vizinho : adjacencia.get(atual)) {
            if (!marcados.contains(vizinho)) {
                dfsRecursivo(vizinho, marcados, visitados);
            }
        }
    }

    public List<String> sugerirAmigos(String nomeUsuario) {
        List<String> sugestoes = new ArrayList<>();

        // Se a pessoa não existe ou não tem amigos, retorna lista vazia
        if (!adjacencia.containsKey(nomeUsuario)) return sugestoes;

        List<String> amigosDiretos = adjacencia.get(nomeUsuario);
        Set<String> candidatos = new HashSet<>();

        // Percorre cada amigo direto
        for (String amigo : amigosDiretos) {
            List<String> amigosDoAmigo = adjacencia.get(amigo);

            // Percorre os amigos do amigo
            for (String candidato : amigosDoAmigo) {
                // Regra:
                // 1. Não pode ser o próprio usuário
                // 2. Não pode ser alguém que JÁ é amigo direto
                if (!candidato.equals(nomeUsuario) && !amigosDiretos.contains(candidato)) {
                    candidatos.add(candidato);
                }
            }
        }

        return new ArrayList<>(candidatos);
    }
}
