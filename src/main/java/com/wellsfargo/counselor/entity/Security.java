package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Security {

    @Id
    @GeneratedValue(
            strategy=
                    GenerationType.IDENTITY
    )

    private Long securityId;

    private String name;

    private String category;

    private Double purchasePrice;

    private Integer quantity;

    public Security(){}

    public Long getSecurityId(){
        return securityId;
    }
}