package com.example.b3.model.dto.response;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Builder
@JacksonXmlRootElement(localName = "itemResponse")
public class ItemResponse {

    private Long id;

    private String name;

    private Double price;

    private Integer quantity;
}
