package com.projeto.sistemaautomotivo.service;

import com.projeto.sistemaautomotivo.model.Veiculo;
import com.projeto.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository repository;

    public VeiculoService(VeiculoRepository repository) {
        this.repository = repository;
    }

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    public Veiculo salvar(Veiculo veiculo) {
        return repository.save(veiculo);
    }

    public Veiculo buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

    public List<Veiculo> buscarPorMarca(String marca) {
        return repository.findByMarca(marca);
    }

    public List<Veiculo> buscarPorModelo(String modelo) {
        return repository.findByModelo(modelo);
    }

    public List<Veiculo> buscarPorAno(Integer ano) {
        return repository.findByAno(ano);
    }

    public List<Veiculo> buscarPorStatus(String status) {
        return repository.findByStatus(status);
    }

}