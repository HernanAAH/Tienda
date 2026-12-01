package com.tdcejercicio.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tdcejercicio.ventas.models.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long>{

}
