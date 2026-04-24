package com.example.repository;

import com.example.entity.AadharEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AadharRepository extends JpaRepository<AadharEntity, Long> {

    public Optional<AadharEntity> findByName(String name);
}
