package com.tdcejercicio.products.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcejercicio.products.dto.ProductoDTO;
import com.tdcejercicio.products.mapper.Mapper;
import com.tdcejercicio.products.models.Producto;
import com.tdcejercicio.products.repository.IProductoRepository;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private IProductoRepository prodRepo;

    @Override
    public List<ProductoDTO> getProducts() {
        return prodRepo.findAll().stream().map(Mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public ProductoDTO saveProduct(ProductoDTO dto) {
        Producto p= Producto.builder()
                    .nombre(dto.getNombre())
                    .descripcion(dto.getDescripcion())
                    .marca(dto.getMarca())
                    .precio(dto.getPrecio())
                    .build();

        return Mapper.toDTO(prodRepo.save(p));
    }

    @Override
    public ProductoDTO getProductById(long id) {
        Producto p= prodRepo.findById(id).orElse(null);
        return Mapper.toDTO(p);
    }

}
