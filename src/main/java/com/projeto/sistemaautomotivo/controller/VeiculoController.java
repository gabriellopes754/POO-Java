package com.projeto.sistemaautomotivo.controller;

import com.projeto.sistemaautomotivo.model.Veiculo;
import com.projeto.sistemaautomotivo.service.VeiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Veiculo> listarTodos() {
        return service.listarTodos();
    }

    @PostMapping
    public Veiculo salvar(@RequestBody Veiculo veiculo) {
        return service.salvar(veiculo);
    }

    @GetMapping("/{id}")
    public Veiculo buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {

        Veiculo existente = service.buscarPorId(id);

        existente.setMarca(veiculo.getMarca());
        existente.setModelo(veiculo.getModelo());
        existente.setAno(veiculo.getAno());
        existente.setCor(veiculo.getCor());
        existente.setPreco(veiculo.getPreco());
        existente.setQuilometragem(veiculo.getQuilometragem());
        existente.setStatus(veiculo.getStatus());

        return service.salvar(existente);
    }

    @GetMapping("/marca/{marca}")
    public List<Veiculo> buscarPorMarca(@PathVariable String marca) {
        return service.buscarPorMarca(marca);
    }

    @GetMapping("/modelo/{modelo}")
    public List<Veiculo> buscarPorModelo(@PathVariable String modelo) {
        return service.buscarPorModelo(modelo);
    }

    @GetMapping("/ano/{ano}")
    public List<Veiculo> buscarPorAno(@PathVariable Integer ano) {
        return service.buscarPorAno(ano);
    }

    @GetMapping("/status/{status}")
    public List<Veiculo> buscarPorStatus(@PathVariable String status) {
        return service.buscarPorStatus(status);
    }

}

