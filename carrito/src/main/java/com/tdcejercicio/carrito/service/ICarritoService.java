package com.tdcejercicio.carrito.service;

import java.util.List;

import com.tdcejercicio.carrito.dto.CarritoDTO;

public interface ICarritoService {

    public List<CarritoDTO> getCarritos();

    public CarritoDTO saveCarrito(Long id);

    public CarritoDTO editCarrito(Long idProducto, Long idCarrito);

    public CarritoDTO getCarritoById(long idCarrito);
}
