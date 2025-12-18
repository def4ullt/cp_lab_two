package org.example.game.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Game extends PanacheEntity {
    public String title;
    public String genre;
    public String platform;
    public Double price;
    public Integer stock;
}
