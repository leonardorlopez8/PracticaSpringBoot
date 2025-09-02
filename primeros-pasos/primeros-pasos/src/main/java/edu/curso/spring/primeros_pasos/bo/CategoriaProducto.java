package edu.curso.spring.primeros_pasos.bo;


import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class CategoriaProducto {

    @Id
    @GeneratedValue
    private Long id;
    private String nombre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CategoriaProducto that = (CategoriaProducto) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() { return 31; }

    public CategoriaProducto(Long id) {
        super();
        this.id = id;

    }

    public CategoriaProducto(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public CategoriaProducto() {

    }

    @Override
    public String toString() {
        return "CategoriaProducto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
