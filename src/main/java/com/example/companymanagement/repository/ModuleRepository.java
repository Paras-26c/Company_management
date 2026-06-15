package com.example.companymanagement.repository;

import com.example.companymanagement.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {

    // Optional (future use ke liye)
    Optional<Module> findByName(String name);

}