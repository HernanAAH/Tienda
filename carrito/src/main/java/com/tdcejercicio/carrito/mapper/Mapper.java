package com.tdcejercicio.carrito.mapper;

import com.tdcejercicio.carrito.dto.CarritoDTO;
import com.tdcejercicio.carrito.models.Carrito;

public class Mapper {

    public static CarritoDTO toDTO(Carrito c){
        if(c==null) return null;
        
        return CarritoDTO.builder()
                .precioTotal(c.getPrecioTotal())
                .build();
    }
}
