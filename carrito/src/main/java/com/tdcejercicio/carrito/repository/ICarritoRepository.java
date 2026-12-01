package com.tdcejercicio.carrito.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tdcejercicio.carrito.models.Carrito;

@Repository
public interface ICarritoRepository extends JpaRepository<Carrito,Long>{

}
