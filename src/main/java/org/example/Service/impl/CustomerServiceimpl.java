package org.example.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.DTOs.CustomerDTO;
import org.example.Entity.CustomerEntity;
import org.example.Repository.CustomerRepository;
import org.example.Service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceimpl implements CustomerService {

    final CustomerRepository repository;

    @Override
    public void addCustomer(CustomerDTO customerDTO) {
        ModelMapper mapper = new ModelMapper();
        CustomerEntity customerEntity = mapper.map(customerDTO, CustomerEntity.class);
        repository.save(customerEntity);
    }

    @Override
    public CustomerDTO getCustomerById(Integer id) {
        Optional<CustomerEntity> customerEntity = repository.findById(id);
        ModelMapper mapper = new ModelMapper();
        CustomerDTO customerDTO = mapper.map(customerEntity, CustomerDTO.class);
        return customerDTO;
    }

    @Override
    public boolean deleteById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public List<CustomerDTO> getAllCustomer() {
        Iterable<CustomerEntity> customerEntitiesList = repository.findAll();
        ModelMapper mapper = new ModelMapper();
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        customerEntitiesList.forEach(customerEntity ->
                customerDTOList.add(mapper.map(customerEntity, CustomerDTO.class)));
        return customerDTOList;
    }

    @Override
    public boolean updateCustomer(CustomerDTO customerDTO, Integer id) {
        Optional<CustomerEntity> customerEntity = repository.findById(id);
        ModelMapper mapper = new ModelMapper();
        CustomerEntity customerUpdateEntity = mapper.map(customerDTO, CustomerEntity.class);
        repository.save(customerUpdateEntity);
        return true;
    }
}
