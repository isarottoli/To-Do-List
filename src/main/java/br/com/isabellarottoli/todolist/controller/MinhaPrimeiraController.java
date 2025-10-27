package br.com.isabellarottoli.todolist.controller;


//utilizamos a controller pra ser a camada entre a requisiçao e quem vai fazer o acesso.
//criacao de uma rota

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/primeiraRota")
public class MinhaPrimeiraController {
    /**
     * Metodos de acesso do HTTP:
     * GET - Buscar uma informacao/dado
     * POST- Adicioar um dado/info
     * PUT - Alterar um dado/info
     * DELETE - Remover um dado/info
     * PATCH - Alterar somente uma parte da info
     */
@GetMapping("/")
    public String primeiraMensagem(){
        return "Funcionou";
    }
}
