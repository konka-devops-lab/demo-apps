package com.example.freight.controller;

import com.example.freight.entity.Freight;
import com.example.freight.service.FreightService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/freight")
public class FreightController {

    private final FreightService service;

    public FreightController(FreightService service) {
        this.service = service;
    }

    @PostMapping
    public Freight create(@RequestBody Freight freight) {
        return service.create(freight);
    }

    @GetMapping
    public List<Freight> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Freight getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Freight update(@PathVariable Long id, @RequestBody Freight freight) {
        return service.update(id, freight);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}