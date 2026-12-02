package com.passioncolombia.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "usuario")
public class Usuario {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_usuario")

private Integer idUsuario;

@NotBlank(message = "El nombre es obligatorio")
@Size(max = 100)
@Column(name = "nombre", nullable = false, length = 100)
private String nombre;

@NotBlank(message = "El apellido es obligatorio")
@Size(max = 100)
@Column(name = "apellido", nullable = false, length = 100)
private String apellido;

@NotBlank(message = "El correo es obligatorio")
@Email(message = "El correo no tiene un formato válido")
@Size(max = 150)
@Column(name = "correo", nullable = false, unique = true, length = 150)
private String correo;

@NotBlank(message = "La contraseña es obligatoria")
@Size(min = 6, max = 255)
@Column(name = "clave", nullable = false, length = 255)
@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
private String clave;

@NotNull(message = "El rol es obligatorio")
@Column(name = "id_rol", nullable = false)
private Integer idRol;
    

    public Usuario() {
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }
}