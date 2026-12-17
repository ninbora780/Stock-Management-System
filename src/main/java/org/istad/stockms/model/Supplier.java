package org.istad.stockms.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    @Column(nullable = false , length = 100 , unique = true)
    private String name;
    @Column(nullable = false , length = 12 , unique = true)
    private String phoneNumber;
    @Column(nullable = false , length = 40 , unique = true)
    private String email;
    @Column(length = 150)
    private String address;
    private Instant createdAt;
    private Instant updateAt;

    @OneToMany(mappedBy = "supplier")
    private List<Product> products;
}
