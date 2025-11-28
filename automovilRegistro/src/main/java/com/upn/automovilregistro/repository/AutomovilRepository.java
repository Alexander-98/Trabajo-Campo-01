package com.upn.automovilregistro.repository;

import com.upn.automovilregistro.model.Automovil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutomovilRepository extends JpaRepository<Automovil, Integer> {
}
