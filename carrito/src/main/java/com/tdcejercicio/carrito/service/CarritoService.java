package com.tdcejercicio.carrito.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcejercicio.carrito.dto.CarritoDTO;
import com.tdcejercicio.carrito.dto.ProductoDTO;
import com.tdcejercicio.carrito.mapper.Mapper;
import com.tdcejercicio.carrito.models.Carrito;
import com.tdcejercicio.carrito.repository.ICarritoRepository;
import com.tdcejercicio.carrito.repository.ProductoAPI;

@Service
public class CarritoService implements ICarritoService{

    @Autowired
    private ICarritoRepository carritoRepo;

    @Autowired
    private ProductoAPI produApi;

    @Override
    public List<CarritoDTO> getCarritos() {
        return carritoRepo.findAll().stream().map(Mapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public CarritoDTO saveCarrito(Long idProducto) {
        ProductoDTO p = produApi.getInfoProducto(idProducto);
        
        Carrito c = Carrito.builder()
                .precioTotal(p.getPrecio())
                .listaProductoId(new ArrayList<>(List.of(idProducto)))
                .build();

        carritoRepo.save(c);

        return CarritoDTO.builder()
            .precioTotal(c.getPrecioTotal())
            .listaProducto(List.of(p))
            .build();
    }

    @Override
    public CarritoDTO editCarrito(Long idPrducto, Long idCarrito) {
        Carrito c=carritoRepo.findById(idCarrito).orElse(null);

        ProductoDTO p = produApi.getInfoProducto(idPrducto);

        c.getListaProductoId().add(idPrducto);
        c.setPrecioTotal(c.getPrecioTotal() + p.getPrecio());

        carritoRepo.save(c);

        List<ProductoDTO> productos=c.getListaProductoId()
                            .stream()
                            .map(produApi::getInfoProducto)
                            .toList();
        
        return CarritoDTO.builder()
                .precioTotal(c.getPrecioTotal())
                .listaProducto(productos)
                .build();
    }

    @Override
    public CarritoDTO getCarritoById(long idCarrito) {
        Carrito carrito = carritoRepo.findById(idCarrito)
            .orElseThrow();

    List<ProductoDTO> productos = carrito.getListaProductoId()
            .stream()
            .map(produApi::getInfoProducto)
            .toList();

    return CarritoDTO.builder()
            .precioTotal(carrito.getPrecioTotal())
            .listaProducto(productos)
            .build();
    }

}
