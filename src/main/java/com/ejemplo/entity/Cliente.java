package com.ejemplo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "cliente")
@Data
@EqualsAndHashCode(callSuper = false) //“Voy a generar equals/hashCode, pero NO voy a llamar a los equals/hashCode de PanacheEntity.”
public class Cliente extends PanacheEntity {
    private String nombre;
    private String email;

}
