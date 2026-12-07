package org.example.Service;

import org.example.DTOs.CustomerDTO;

import java.util.List;

public interface CustomerService {
    public void addCustomer(CustomerDTO customerDTO);
    CustomerDTO getCustomerById(Integer id);
    boolean deleteById(Integer id);
    List<CustomerDTO> getAllCustomer();
    boolean updateCustomer(CustomerDTO customerDTO, Integer id);
}
