package edu.ijse.customerservice.service;

import edu.ijse.customerservice.dto.CustomerDTO;
import java.util.ArrayList;

public interface CustomerService {

    void save(CustomerDTO customerDTO) throws Exception;
    void update(CustomerDTO customerDTO) throws Exception;
    void delete(Long customerId) throws Exception;
    CustomerDTO search (Long customerId) throws Exception;
    ArrayList<CustomerDTO> getAll() throws Exception;

}
