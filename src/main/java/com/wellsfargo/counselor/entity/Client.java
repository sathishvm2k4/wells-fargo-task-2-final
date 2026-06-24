package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Client {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )

    private Long clientId;

    private String firstName;

    private String lastName;

    private String email;

    @ManyToOne
    private Advisor advisor;

    @OneToOne
    private Portfolio portfolio;

    public Client(){}

    public Client(
            String firstName,
            String lastName,
            String email
    ){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
    }

    public Long getClientId(){
        return clientId;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(
            String firstName
    ){
        this.firstName=
                firstName;
    }
}