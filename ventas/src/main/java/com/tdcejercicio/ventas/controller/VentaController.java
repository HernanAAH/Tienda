package com.tdcejercicio.ventas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tdcejercicio.ventas.dto.VentaDTO;
import com.tdcejercicio.ventas.service.IVentaService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @Value("${server.port}")
    private int serverPort;

    @GetMapping("")
    public List<VentaDTO> getVentas() {
        return ventaService.getVentas(); 
    }

    @PostMapping("/carrito/{idCarrito}")
    public VentaDTO postVentaDTO(@PathVariable Long idCarrito) {
        return ventaService.saveVenta(idCarrito);
    }
    
    @GetMapping("/{idVenta}")
    public VentaDTO getVentaById(@PathVariable Long idVenta) {
        System.out.println("------estoy en el puerto: " + serverPort);
        return ventaService.getInfoVentaById(idVenta);
    }
    
}
