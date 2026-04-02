package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    // Lista na memória para guardar os produtos enquanto o servidor estiver ligado
    private static List<Produto> listaDeProdutos = new ArrayList<>(List.of(
            new Produto(1, "Produto de Teste", 99.90)
    ));
    private static Integer proximoId = 1;

    // GET: Listar todos os produtos
    @GetMapping
    public List<Produto> listarTodos() {
        return listaDeProdutos;
    }

    // GET: Buscar um produto específico pelo ID
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Integer id) {
        return listaDeProdutos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // POST: Adicionar um novo produto
    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        produto.setId(proximoId++);
        listaDeProdutos.add(produto);
        return produto;
    }

    // PATCH: Atualizar apenas alguns dados do produto
    @PatchMapping("/{id}")
    public Produto atualizar(@PathVariable Integer id, @RequestBody Produto dadosNovos) {
        for (Produto p : listaDeProdutos) {
            if (p.getId().equals(id)) {
                if (dadosNovos.getNome() != null) p.setNome(dadosNovos.getNome());
                if (dadosNovos.getPreco() != null) p.setPreco(dadosNovos.getPreco());
                return p;
            }
        }
        return null;
    }

    // DELETE: Remover um produto
    @DeleteMapping("/{id}")
    public String remover(@PathVariable Integer id) {
        boolean removido = listaDeProdutos.removeIf(p -> p.getId().equals(id));
        return removido ? "Produto removido!" : "Produto não encontrado.";
    }
}