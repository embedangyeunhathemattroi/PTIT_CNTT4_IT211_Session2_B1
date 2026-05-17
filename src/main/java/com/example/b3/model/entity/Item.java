package com.example.b3.model.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "items")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

// hỗ trợ XML
@JacksonXmlRootElement(localName = "item")

public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;

    private Double price;

    private Integer quantity;
}