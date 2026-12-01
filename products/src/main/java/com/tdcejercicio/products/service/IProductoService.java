package com.tdcejercicio.products.service;

import java.util.List;

import com.tdcejercicio.products.dto.ProductoDTO;

public interface IProductoService {

    public List<ProductoDTO> getProducts();

    public ProductoDTO saveProduct(ProductoDTO p);

    public ProductoDTO getProductById(long id);
}
