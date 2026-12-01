package com.tdcejercicio.products.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tdcejercicio.products.models.Producto;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long>{

}
