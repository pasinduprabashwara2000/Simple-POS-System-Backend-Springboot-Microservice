package edu.ijse.customerservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CustomerDTO {

    private Long customerId;
    private String fullName;
    private String email;
    private String contactNo;
    private String address;

}
