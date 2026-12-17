package org.istad.stockms.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Setter
@Getter
@Entity
@NoArgsConstructor
@Table(name = "inventories")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    @Column(nullable = false)
    private Integer quantity;
    @Column(nullable = false)
    private Boolean isAvailable;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private Instant updatedAt;

}
