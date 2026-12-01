package com.tdcejercicio.carrito.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.tdcejercicio.carrito.dto.CarritoDTO;
import com.tdcejercicio.carrito.service.ICarritoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("carritos")
public class CarritoController {

    @Autowired
    private ICarritoService carritoService;

    @GetMapping("")
    public List<CarritoDTO> getCarritos() {
        return carritoService.getCarritos();
    }

    
    @PostMapping("/{idProducto}")
    public CarritoDTO postCarrito(@PathVariable Long idProducto) {
        return carritoService.saveCarrito(idProducto);
    }
    
    @PutMapping("/{idCarrito}/producto/{idProducto}")
    public CarritoDTO putCarrito(@PathVariable Long idProducto, @PathVariable Long idCarrito) {
        return carritoService.editCarrito(idProducto, idCarrito);
    }

    @GetMapping("/info/{idCarrito}")
    public CarritoDTO getCarritoById(@PathVariable Long idCarrito) {
        return carritoService.getCarritoById(idCarrito);
    }
    
}
