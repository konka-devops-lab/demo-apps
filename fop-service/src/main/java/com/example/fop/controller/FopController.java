package com.example.fop.controller;

import com.example.fop.entity.Fop;
import com.example.fop.service.FopService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fop")
public class FopController {

    private final FopService service;

    public FopController(FopService service) {
        this.service = service;
    }

    @PostMapping
    public Fop create(@RequestBody Fop fop) {
        return service.create(fop);
    }

    @GetMapping
    public List<Fop> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Fop getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Fop update(@PathVariable Long id, @RequestBody Fop fop) {
        return service.update(id, fop);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}