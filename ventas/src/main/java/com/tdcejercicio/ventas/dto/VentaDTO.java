package com.tdcejercicio.ventas.dto;

import java.time.LocalDate;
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
public class VentaDTO {

    private Long idVenta;
    private LocalDate fecha;
    private Double precioTotal;
    private List<ProductoDTO> productos;
}
