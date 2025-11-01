/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.eti.kge.helloapi1.api.controller;

import br.eti.kge.helloapi1.domain.model.Cliente;
import br.eti.kge.helloapi1.repositories.ClienteRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author KGe
 */
@RestController
@CrossOrigin
public class ClienteController {
    
    @Autowired
    ClienteRepository clienteRepository;
    
    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> listar() {
        
        List<Cliente> listaClientes = clienteRepository.findAll();
        
        if (!listaClientes.isEmpty()) {
            return ResponseEntity.ok(listaClientes);
        } else {
            return ResponseEntity.notFound().build();
        }

    }
    
    @GetMapping("/cliente/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable int id) {
        Optional c = clienteRepository.findById(id);
        if (c.isPresent()) {
            return ResponseEntity.ok((Cliente)c.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/cliente")
    public Cliente addCliente(@RequestBody Cliente cliente) {
        
        Cliente c = clienteRepository.save(cliente);
        
        return c;
        
    }
    
}
