package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTOs.CustomerDTO;
import org.example.Service.CustomerService;
import org.example.Service.impl.CustomerServiceimpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@CrossOrigin
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;

    @PostMapping("/add")
    public void addCustomer(@RequestBody CustomerDTO customerDTO){
        service.addCustomer(customerDTO);
    }

    @GetMapping("/get/{id}")
    CustomerDTO getCustomerById(@PathVariable Integer id){
        CustomerDTO customerById = service.getCustomerById(id);
        return customerById;
    }

    @DeleteMapping("/delete/{id}")
    boolean deleteById(@PathVariable Integer id){
        boolean deleted = service.deleteById(id);
        return deleted;
    }

    @GetMapping("/get-all")
    List<CustomerDTO> getAllCustomer(){
        List<CustomerDTO> customerDTOList = service.getAllCustomer();
        return customerDTOList;
    }

    @PutMapping("/update/{id}")
    boolean updateCustomer(@PathVariable Integer id, @RequestBody CustomerDTO customerDTO){
        boolean updatedCustomer = service.updateCustomer(customerDTO, id);
        return updatedCustomer;
    }
}
