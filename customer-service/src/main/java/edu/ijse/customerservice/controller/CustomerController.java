package edu.ijse.customerservice.controller;

import edu.ijse.customerservice.dto.CustomerDTO;
import edu.ijse.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping(value = "/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> save(@RequestBody CustomerDTO customerDTO) throws Exception {
        customerService.save(customerDTO);
        return ResponseEntity.ok().body("Customer Save Successfully");
    }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> update(@RequestBody CustomerDTO customerDTO) throws Exception {
        customerService.update(customerDTO);
        return ResponseEntity.ok().body("Customer Update Successfully");
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long customerId) throws Exception {
        customerService.delete(customerId);
        return ResponseEntity.ok().body("Customer Delete Successfully");
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CustomerDTO> search (@PathVariable("id") Long customerId) throws Exception {
        CustomerDTO customerDTO = customerService.search(customerId);
        return ResponseEntity.ok().body(customerDTO);
    }

    @GetMapping
    public ResponseEntity<?> getAll() throws Exception {
        ArrayList <CustomerDTO> customerDTOS = customerService.getAll();
        return ResponseEntity.ok().body(customerDTOS);
    }

}
