package com.tdcejercicio.ventas.mapper;

import com.tdcejercicio.ventas.dto.VentaDTO;
import com.tdcejercicio.ventas.models.Venta;

public class Mapper {

    public static VentaDTO toDTO(Venta v){
        if(v==null){
            return null;
        }
        return VentaDTO.builder()
                .fecha(v.getFecha())
                .precioTotal(v.getPrecioTotal())
                .build();
    }
}
