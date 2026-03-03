package com.example.parcel.controller;

import com.example.parcel.entity.Parcel;
import com.example.parcel.service.ParcelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parcel")
public class ParcelController {

    private final ParcelService service;

    public ParcelController(ParcelService service) {
        this.service = service;
    }

    @PostMapping
    public Parcel create(@RequestBody Parcel parcel) {
        return service.create(parcel);
    }

    @GetMapping
    public List<Parcel> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Parcel getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Parcel update(@PathVariable Long id, @RequestBody Parcel parcel) {
        return service.update(id, parcel);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}