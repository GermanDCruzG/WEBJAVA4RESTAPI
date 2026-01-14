package com.blog.blog.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "posteos")

public class Posteo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String contenido;
    private String fecha;

//    // ONE TO MANY
//    @OneToMany(mappedBy = "titulo", cascade = CascadeType.ALL, orphanRemoval = true)
//    @JsonManagedReference
//    private List<Posteo> titulos;
//
//    // ONE TO ONE
//    @OneToOne(mappedBy = "posteo", cascade = CascadeType.ALL)
//    //@JsonManagedReference
//    private Titulo titulopost;
//
//    // MANY TO MANY
//    @ManyToMany
//    @JoinTable(
//            name = "posteo_titulo",
//            joinColumns = @JoinColumn(name = "posteo_id"),
//            inverseJoinColumns = @JoinColumn(name = "titulo_id")
//    )
//    private List<Titulo> titulos;

    public Posteo() {
    }

    public Posteo(Long id, String titulo, String contenido, String fecha) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.fecha = fecha;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

}
