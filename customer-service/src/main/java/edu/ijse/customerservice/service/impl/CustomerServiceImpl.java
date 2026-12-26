package edu.ijse.customerservice.service.impl;

import edu.ijse.customerservice.dto.CustomerDTO;
import edu.ijse.customerservice.exception.CustomException;
import edu.ijse.customerservice.repository.CustomerRepository;
import edu.ijse.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import edu.ijse.customerservice.entity.Customer;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public void save(CustomerDTO customerDTO) throws Exception {

        try {
            Customer customer = new Customer(
                    customerDTO.getCustomerId(),
                    customerDTO.getFullName(),
                    customerDTO.getEmail(),
                    customerDTO.getContactNo(),
                    customerDTO.getAddress()
            );

            customerRepository.save(customer);
        } catch (Exception e) {
            throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Failed to Save Customer : " + e.getMessage());
        }

    }

    @Override
    public void update(CustomerDTO customerDTO) throws Exception {

        try {
            Optional <Customer> optionalCustomer = customerRepository.findById(customerDTO.getCustomerId());

            Customer customer = optionalCustomer.get();

            customer.setCustomerId(customerDTO.getCustomerId());
            customer.setFullName(customerDTO.getFullName());
            customer.setEmail(customerDTO.getEmail());
            customer.setContactNo(customerDTO.getContactNo());
            customer.setAddress(customerDTO.getAddress());

            customerRepository.save(customer);
        } catch (Exception e) {
            throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Failed to Update Customer : " + e.getMessage());
        }

    }

    @Override
    public void delete(Long customerId) throws Exception {

        try {
            if (!customerRepository.existsById(customerId)){
                throw new CustomException(HttpStatus.NOT_FOUND.value(), "Customer Not Found");
            }

            customerRepository.deleteById(customerId);
        } catch (Exception e) {
            throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Failed to Delete Customer : " + e.getMessage());
        }

    }

    @Override
    public CustomerDTO search(Long customerId) throws Exception {
        try {
            Optional <Customer> optionalCustomer = customerRepository.findById(customerId);

            if (optionalCustomer.isEmpty()) {
                throw new CustomException(HttpStatus.NOT_FOUND.value(), "Customer Not Found");
            }

            Customer customer = optionalCustomer.get();

            return new CustomerDTO(
                   customer.getCustomerId(),
                   customer.getFullName(),
                   customer.getEmail(),
                   customer.getContactNo(),
                   customer.getAddress()
            );

        } catch (Exception e) {
            throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Failed to Find Customer : " + e.getMessage());
        }
    }

    @Override
    public ArrayList<CustomerDTO> getAll() throws Exception {
        try {
            List <Customer> customers = customerRepository.findAll();
            ArrayList <CustomerDTO> customerDTOS = new ArrayList<>();

            for (Customer customer : customers) {
                customerDTOS.add(new CustomerDTO(
                        customer.getCustomerId(),
                        customer.getFullName(),
                        customer.getEmail(),
                        customer.getContactNo(),
                        customer.getAddress()
                ));
            }

            return customerDTOS;

        } catch (Exception e) {
            throw new CustomException(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Failed to Load Customers : " + e.getMessage());
        }
    }
}
