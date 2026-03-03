package com.example.fop.service;

import com.example.fop.entity.Fop;
import com.example.fop.repository.FopRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FopService {

    private final FopRepository repository;

    public FopService(FopRepository repository) {
        this.repository = repository;
    }

    public Fop create(Fop fop) {
        return repository.save(fop);
    }

    public List<Fop> getAll() {
        return repository.findAll();
    }

    public Fop getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("FOP not found"));
    }

    public Fop update(Long id, Fop fop) {
        Fop existing = getById(id);
        existing.setOrderName(fop.getOrderName());
        existing.setCustomer(fop.getCustomer());
        existing.setAmount(fop.getAmount());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}