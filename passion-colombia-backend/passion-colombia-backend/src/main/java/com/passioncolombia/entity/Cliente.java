package com.passioncolombia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "cliente")
public class Cliente {

        @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private LocalDateTime fechaRegistro;

    @NotNull(message = "El usuario que registra es obligatorio")
    @Column(name = "id_usuario_captura", nullable = false)
    private Integer idUsuarioCaptura;

    @NotBlank(message = "El nombre es obligatorio")
@Size(max = 100)
@Column(name = "nombre", nullable = false, length = 100)
private String nombre;

@NotBlank(message = "El apellido es obligatorio")
@Size(max = 100)
@Column(name = "apellido", nullable = false, length = 100)
private String apellido;

@NotBlank(message = "El celular es obligatorio")
@Size(max = 20)
@Column(name = "celular", nullable = false, unique = true, length = 20)
private String celular;

@Email(message = "El correo no tiene un formato válido")
@Size(max = 150)
@Column(name = "correo", length = 150)
private String correo;

@Size(max = 255)
@Column(name = "interes", length = 255)
private String interes;

    public Cliente() {
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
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

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getInteres() {
        return interes;
    }

    public void setInteres(String interes) {
        this.interes = interes;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getIdUsuarioCaptura() {
        return idUsuarioCaptura;
    }

    public void setIdUsuarioCaptura(Integer idUsuarioCaptura) {
        this.idUsuarioCaptura = idUsuarioCaptura;
    }
}