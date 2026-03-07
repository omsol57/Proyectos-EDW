package com.product.tienda.service;

import java.util.List;
import com.product.tienda.dto.*;

public interface ProductService {

    ProductResponse create(CreateProductRequest request);

    List<ProductResponse> list();

    ProductResponse getById(Long id);

    ProductResponse update(Long id, UpdateProductRequest request);

    void delete(Long id);
}
