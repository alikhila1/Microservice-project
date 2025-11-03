package com.levi.microservicedemo.domain;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Getter
@Setter
@Document("pc_portable")
public class PcPortable {

    @Id
    private String id;
    private String type;
    private String reference;
    private String title;
    private String description;
    private String link;
    private String price;
    private String marque;

    // Constructors, getters, and setters can be added here if needed
}
