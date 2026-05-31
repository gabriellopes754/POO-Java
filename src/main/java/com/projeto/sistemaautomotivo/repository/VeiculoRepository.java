package com.projeto.sistemaautomotivo.repository;

import com.projeto.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarca(String marca);

    List<Veiculo> findByModelo(String modelo);

    List<Veiculo> findByAno(Integer ano);

    List<Veiculo> findByStatus(String status);
}