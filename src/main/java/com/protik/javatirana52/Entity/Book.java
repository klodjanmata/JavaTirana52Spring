package com.protik.javatirana52.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Table
@Entity(name = "book")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String author;
    private int price;


}
