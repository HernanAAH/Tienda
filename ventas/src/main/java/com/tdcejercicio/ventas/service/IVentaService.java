package com.tdcejercicio.ventas.service;

import java.util.List;

import com.tdcejercicio.ventas.dto.VentaDTO;

public interface IVentaService {

    public List<VentaDTO> getVentas();
    
    public VentaDTO saveVenta(Long idCarrito);

    public VentaDTO getInfoVentaById(Long idVenta);
}
