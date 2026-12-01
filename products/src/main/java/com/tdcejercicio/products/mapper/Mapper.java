package com.tdcejercicio.products.mapper;

import com.tdcejercicio.products.dto.ProductoDTO;
import com.tdcejercicio.products.models.Producto;

public class Mapper {

    public static ProductoDTO toDTO(Producto p){
        if (p==null) return null;
        
        return ProductoDTO.builder()
            .nombre(p.getNombre())
            .descripcion(p.getDescripcion())
            .marca(p.getMarca())
            .precio(p.getPrecio())
            .build();
    }
}
