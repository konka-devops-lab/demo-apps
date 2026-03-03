package com.example.freight.service;

import com.example.freight.entity.Freight;
import com.example.freight.repository.FreightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FreightService {

    private final FreightRepository repository;

    public FreightService(FreightRepository repository) {
        this.repository = repository;
    }

    public Freight create(Freight freight) {
        return repository.save(freight);
    }

    public List<Freight> getAll() {
        return repository.findAll();
    }

    public Freight getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Freight not found"));
    }

    public Freight update(Long id, Freight freight) {
        Freight existing = getById(id);
        existing.setShipmentName(freight.getShipmentName());
        existing.setOrigin(freight.getOrigin());
        existing.setDestination(freight.getDestination());
        existing.setWeight(freight.getWeight());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}