package com.github.jefftorresx.produtosapi.controller;


import com.github.jefftorresx.produtosapi.model.Produto;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @PostMapping
    public String salvar(@RequestBody Produto produto){

        System.out.println("Produto salvo: " + produto.getNome());
        return "Salvo";
    }
}
