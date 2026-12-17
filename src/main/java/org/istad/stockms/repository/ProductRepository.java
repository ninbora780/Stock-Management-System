package org.istad.stockms.repository;

import org.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product , Integer> {

    @Query("""
           select distinct p
           from Product as p
           join p.inventories as inventory
           where p.isAvailable = ?1 and inventory.quantity > ?2
                """)
    List<Product> findAvailableProduct(Boolean isAvailable , Integer quantity);

}
