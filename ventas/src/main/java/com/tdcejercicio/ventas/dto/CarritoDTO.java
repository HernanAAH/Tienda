package com.tdcejercicio.ventas.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class CarritoDTO {
    
    private Double precioTotal;
    private List<ProductoDTO> listaProductos;
}
