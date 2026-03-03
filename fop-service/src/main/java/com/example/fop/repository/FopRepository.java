package com.example.fop.repository;

import com.example.fop.entity.Fop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FopRepository extends JpaRepository<Fop, Long> {
}