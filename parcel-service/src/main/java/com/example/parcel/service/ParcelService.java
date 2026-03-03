package com.example.parcel.service;

import com.example.parcel.entity.Parcel;
import com.example.parcel.repository.ParcelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelService {

    private final ParcelRepository repository;

    public ParcelService(ParcelRepository repository) {
        this.repository = repository;
    }

    public Parcel create(Parcel parcel) {
        return repository.save(parcel);
    }

    public List<Parcel> getAll() {
        return repository.findAll();
    }

    public Parcel getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
    }

    public Parcel update(Long id, Parcel parcel) {
        Parcel existing = getById(id);
        existing.setParcelName(parcel.getParcelName());
        existing.setSender(parcel.getSender());
        existing.setReceiver(parcel.getReceiver());
        existing.setPrice(parcel.getPrice());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}