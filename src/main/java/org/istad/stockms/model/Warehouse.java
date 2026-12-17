package org.istad.stockms.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false , length = 150)
    private String name;
    @Column(length = 150 , nullable = false)
    private String locationAddress;
    @Column(length = 150)
    private String localMap;
    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
}
