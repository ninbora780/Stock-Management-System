package org.istad.stockms.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "parents_id")
    private Category parentsCategory;

    @Column(length = 30, nullable = false)
    private String name;

    @Column(length = 255)
    private String icon;

    @JsonIgnore
    @OneToMany(mappedBy = "category")
    private List<Product> products;

}