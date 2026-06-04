package org.example.categorysample.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Category {
    private String uuid;
    private String categoryName;
    private String categoryDescription;
    private LocalDateTime createdDate;
    private List<Product> products = new ArrayList<>();
}
