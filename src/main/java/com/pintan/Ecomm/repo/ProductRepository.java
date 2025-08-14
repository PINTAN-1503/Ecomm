package com.pintan.Ecomm.repo;

import com.pintan.Ecomm.model.Product;
import com.pintan.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
