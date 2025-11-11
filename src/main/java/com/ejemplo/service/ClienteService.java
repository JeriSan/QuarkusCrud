package com.ejemplo.service;


import com.ejemplo.entity.Cliente;
import com.ejemplo.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ClienteService {
    @Inject
    ClienteRepository clienteRepository;

    public List<Cliente> getAll() {
        return clienteRepository.listAll();
    }

    public Cliente getById(Long id) {
        return clienteRepository.findById(id);
    }

    @Transactional
    public Cliente create(Cliente cliente) {
        clienteRepository.persist(cliente);
        return cliente;
    }

    @Transactional
    public Cliente update(Long id, Cliente cliente) {
        Cliente existing = clienteRepository.findById(id);
        if (existing == null) {
            return null;
        }
        existing.setNombre(cliente.getNombre());
        existing.setEmail(cliente.getEmail());
        return existing;
    }

    @Transactional
    public boolean delete(Long id) {
        return clienteRepository.deleteById(id);
    }
}
