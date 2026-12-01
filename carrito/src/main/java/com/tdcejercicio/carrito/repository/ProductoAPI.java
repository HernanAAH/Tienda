package com.tdcejercicio.carrito.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tdcejercicio.carrito.dto.ProductoDTO;

@FeignClient(name="producto")
public interface ProductoAPI {

    @GetMapping("/productos/info/{idProducto}")
    public ProductoDTO getInfoProducto(@PathVariable Long idProducto);
}
