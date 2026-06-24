package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(
            strategy=
                    GenerationType.IDENTITY
    )

    private Long portfolioId;

    @OneToOne
    private Client client;

    public Portfolio(){}

    public Long getPortfolioId(){
        return portfolioId;
    }
}