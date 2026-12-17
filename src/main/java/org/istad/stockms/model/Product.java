package org.istad.stockms.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(length = 100, nullable = false)
        private String name;

        @Column(columnDefinition = "TEXT")
        private String description;

        @Column(nullable = false)
        private BigDecimal unitPrice;

        @Column(nullable = false)
        private BigDecimal priceOut;

        private Integer alertQuantity;

        private String unitOfMeasure;

        @Column(nullable = false)
        private Boolean isAvailable;

        @JsonIgnore
        @ManyToOne
        private Category category;

        @Column(nullable = false , unique = true , length = 60)
        private String skuCode;

        @JsonIgnore
        @ManyToOne
        private Supplier supplier;

        @OneToMany(mappedBy = "product")
        private List<Inventory> inventories;

        @ManyToOne
        private User user;
    }
