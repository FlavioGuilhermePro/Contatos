package com.example.contatos.service;

import com.example.contatos.repository.ContatoRepository;
import lombok.RequiredArgsConstructor;
import com.example.contatos.model.Contato;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContatoService {
    private final ContatoRepository contatoRepository;

    public void criarContato(Contato contato){
        contatoRepository.save(contato);
    }

    public List<Contato> listarContatos(){
        return contatoRepository.findAll();
    }

    public void deletarContato(Long id){
        contatoRepository.deleteById(id);
    }

    public Contato buscarPorId(Long id){
        return contatoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));
    }

    public void atualizarContato(Contato contato){
         contatoRepository.save(contato);
    }



}
