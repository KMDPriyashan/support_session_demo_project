package org.example.Repository;

import org.example.Entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends
        CrudRepository<CustomerEntity, Integer> {
}
