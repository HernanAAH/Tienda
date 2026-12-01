package com.tdcejercicio.ventas.service;

import java.time.LocalDate;
import java.util.List;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tdcejercicio.ventas.dto.CarritoDTO;
import com.tdcejercicio.ventas.dto.ProductoDTO;
import com.tdcejercicio.ventas.dto.VentaDTO;
import com.tdcejercicio.ventas.mapper.Mapper;
import com.tdcejercicio.ventas.models.Venta;
import com.tdcejercicio.ventas.repository.CarritoAPI;
import com.tdcejercicio.ventas.repository.VentaRepository;

@Service
public class VentaService implements IVentaService{

    @Autowired
    private VentaRepository ventaRepo;

    @Autowired
    private CarritoAPI carritoApi;

    @Override
    public List<VentaDTO> getVentas() {
        return ventaRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    @CircuitBreaker(name = "carrito", fallbackMethod = "fallbackSaveVenta")
    public VentaDTO saveVenta(Long idCarrito) {
        CarritoDTO c = carritoApi.getInfoCarrito(idCarrito);

        Double precioTotal = c.getPrecioTotal();
        
        List<ProductoDTO> productos = c.getListaProductos();

        LocalDate fecha = LocalDate.now();

        Venta v = Venta.builder()
                    .fecha(fecha)
                    .precioTotal(precioTotal)
                    .carritos(List.of(idCarrito))
                    .build();

        ventaRepo.save(v);

        return VentaDTO.builder()
            .fecha(v.getFecha())
            .precioTotal(precioTotal)
            .productos(productos)
            .build();
    }

    public VentaDTO fallbackSaveVenta(Long idCarrito, Exception e){
        System.out.println("servicio carrito no disponible" + e.getMessage());
        
        return VentaDTO.builder()
                .fecha(LocalDate.now())
                .precioTotal(0.0)
                .productos(List.of())
                .build();
    }

    @Override
    public VentaDTO getInfoVentaById(Long idVenta) {
        return Mapper.toDTO(ventaRepo.findById(idVenta).orElse(null));
    }

}
