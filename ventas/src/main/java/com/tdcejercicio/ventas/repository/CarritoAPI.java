package com.tdcejercicio.ventas.repository;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tdcejercicio.ventas.dto.CarritoDTO;

@FeignClient(name = "carrito", url = "http://localhost:8080")
public interface CarritoAPI {

    @GetMapping("carritos/info/{idCarrito}")
    public CarritoDTO getInfoCarrito(@PathVariable Long idCarrito);
}
