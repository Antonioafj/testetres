package com.antonio.testetres.entities;

import com.antonio.testetres.enums.AssetType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "asset_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private String symbol;

    @Enumerated(EnumType.STRING)
    private AssetType type;

    @OneToOne(mappedBy = "asset")
    private Quote quote;

    @OneToMany(mappedBy = "asset")
    private List<Position> positions;
}
