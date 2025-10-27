package com.ejemplo.registro_carros.service;

import com.ejemplo.registro_carros.entity.Carro;
import com.ejemplo.registro_carros.repository.CarroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarroService {

    private final CarroRepository repository;

    public CarroService(CarroRepository repository) {
        this.repository = repository;
    }

    public List<Carro> listar() {
        return repository.findAll();
    }

    public Carro guardar(Carro carro) {
        return repository.save(carro);
    }

    public Carro buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
