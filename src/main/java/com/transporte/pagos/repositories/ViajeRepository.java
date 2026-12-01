package com.transporte.pagos.repositories;

import com.transporte.pagos.entities.Viaje;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ViajeRepository extends JpaRepository<Viaje, Integer> {
    Optional<Viaje> findByViajeId(Integer viajeId);
}
