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
@Table(name = "stock_transactions")
public class StockTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;
    @Column(nullable = false)
    private Integer quantity;
    @ManyToOne
    private Product product;
    @ManyToOne
    private Warehouse warehouse;
    @Enumerated(EnumType.STRING)
    @Column(length = 10 , nullable = false)
    private StockTransactionType type;
    @Column(nullable = false)
    private Instant createdAt;
}
