package com.tdcejercicio.products.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController;

import com.tdcejercicio.products.dto.ProductoDTO;
import com.tdcejercicio.products.service.IProductoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Value("${server.port}")
    private int serverPort;

    @Autowired
    private IProductoService prodService;

    @GetMapping("")
    public List<ProductoDTO> getProductos() {
        return prodService.getProducts();
    }

    @PostMapping("")
    public ProductoDTO postProducto(@RequestBody ProductoDTO dto) {
        return prodService.saveProduct(dto);
    }

    @GetMapping("/info/{idProducto}")
    public ProductoDTO getProductoById(@PathVariable ("idProducto") Long idProducto){

        System.out.println("----- estoy en el puerto: " + serverPort);
        return prodService.getProductById(idProducto);
    }
        
}
