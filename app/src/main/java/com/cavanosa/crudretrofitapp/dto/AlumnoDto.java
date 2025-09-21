package com.cavanosa.crudretrofitapp.dto;

public class AlumnoDto {

  private String nombre;

  private String apellido;

  private Integer edad;



    // ✅ Constructor vacío (necesario para frameworks como Spring, Jackson, Hibernate)
    public AlumnoDto() {
    }

    public AlumnoDto(String nombre, String apellido, Integer edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    // (Opcional) Getters y Setters si los necesitas
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }




}
