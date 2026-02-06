package com.demo.ordermanagement.repositories;

import com.demo.ordermanagement.entities.product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productRepo extends JpaRepository<product,Long> {
}
