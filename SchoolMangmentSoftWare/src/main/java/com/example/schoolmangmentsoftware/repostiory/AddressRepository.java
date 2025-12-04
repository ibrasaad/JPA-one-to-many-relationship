package com.example.schoolmangmentsoftware.repostiory;

import com.example.schoolmangmentsoftware.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address , Integer> {

    Address findAddressById(Integer id);
}
