package edu.ijse.productservice.service;

import edu.ijse.productservice.dto.ProductDTO;
import java.util.ArrayList;

public interface ProductService {

    void save (ProductDTO productDTO) throws Exception;
    void update (ProductDTO productDTO) throws Exception;
    void delete (Long productId) throws Exception;
    ProductDTO search (Long productId) throws Exception;
    ArrayList <ProductDTO> getAll() throws Exception;

}
