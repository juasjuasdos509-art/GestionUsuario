package com.example.gestionusuarios.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*; //la mitad de los import no hacen nada, gracias autogenerar
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Setter
    @Getter
    @NotBlank(message = "El Nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
    private String Nombre;

    @Setter
    @Getter
    @NotBlank(message = "Los Apellidos son obligatorios")
    @Size(max = 50, message = "los apellidos no pueden superar los 50 caracteres")
    private String apellidos;


    private LocalDate FechaN;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(max = 9, min = 9, message = "dni invalido, debe tener un valor de 9")
    private String dni;

    @NotBlank(message = "El generoFavorito es obligatorio")
    @Size(max = 93, min = 1, message = "dni invalido, debe tener un valor de 9")
    private String generoFavorito;

    @Getter
    @Setter
    @NotNull(message = "punto de espectador")
    @Min(value = 0, message = "0 es la puntuacion minima")
    @Max(value = 1000000, message = "1 millon es la puntuacion maxima")
    private Integer puntosE;

    public Usuario(String Nombre, String apellidos, LocalDate FechaN, String dni, String generoFavorito, Integer puntosE) {
        this.Nombre = Nombre;
        this.apellidos = apellidos;
        this.FechaN = FechaN;
        this.dni = dni;
        this.generoFavorito = generoFavorito;
        this.puntosE = puntosE;
    }

    public Usuario() {

    }
/*
    public @NotBlank(message = "El DNI es obligatorio") //esto de @size me salia en recomendacion de codigo
    @Size(max = 9, min = 9, message = "dni invalido, debe tener un valor de 9")
    Long getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni == null ? null : dni;
        //y esto tambien me salia en el autocompletar y solucionar error, casi que lo hace solo
    }*/

    public LocalDate getFechaN() {
        return FechaN;
    }
    public void setFechaN(LocalDate FechaN) {
        this.FechaN = FechaN;
    }

    public String getGeneroFavorito() {
        return generoFavorito;
    }
    public void setGeneroFavorito(String generoFavorito) {
        this.generoFavorito = generoFavorito;
    }

}

