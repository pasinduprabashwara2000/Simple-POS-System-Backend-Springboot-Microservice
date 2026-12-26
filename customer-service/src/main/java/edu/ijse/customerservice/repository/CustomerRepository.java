package edu.ijse.customerservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.ijse.customerservice.entity.Customer;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
