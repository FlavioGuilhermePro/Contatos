package com.example.contatos.controller;

import com.example.contatos.service.ContatoService;
import lombok.RequiredArgsConstructor;
import com.example.contatos.model.Contato;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/contatos")
public class ContatoController {
    private final ContatoService contatoService;

    @PostMapping("/criarcontato")
    public String criarContato(@ModelAttribute Contato contato){
        contatoService.criarContato(contato);
        return "redirect:/contatos";
    }

    @GetMapping
    public String listarContatos(Model model){
        model.addAttribute("contatos",contatoService.listarContatos());
        model.addAttribute("novoContato", new Contato());
        return "contatos";
    }

    @PostMapping("/deletar/{id}")
    public String deletarContato(@PathVariable Long id){
        contatoService.deletarContato(id);
        return "redirect:/contatos";
    }
    @GetMapping("/editar/{id}")
    public String editarContato(@PathVariable Long id, Model model){
        Contato contato = contatoService.buscarPorId(id);
        model.addAttribute("contato",contato);
        return "editar-contatos";
    }
    @PostMapping("/atualizar")
    public String atualizarContato(@ModelAttribute Contato contato){
        contatoService.atualizarContato(contato);
        return "redirect:/contatos";
    }






}
