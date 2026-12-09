package app.utl.proyecto_mundial_2026.entity;

import java.math.BigDecimal;

public class BoletoEntity {

    private Integer idBoleto;
    private String asiento;
    private String zona;
    private BigDecimal precio;
    private Integer idPartido;
    private Integer idAficionado;

    public BoletoEntity() {
    }

    public BoletoEntity(Integer idBoleto, String asiento, String zona, BigDecimal precio, Integer idPartido, Integer idAficionado) {
        this.idBoleto = idBoleto;
        this.asiento = asiento;
        this.zona = zona;
        this.precio = precio;
        this.idPartido = idPartido;
        this.idAficionado = idAficionado;
    }

    public Integer getIdBoleto() {
        return idBoleto;
    }

    public void setIdBoleto(Integer idBoleto) {
        this.idBoleto = idBoleto;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(Integer idPartido) {
        this.idPartido = idPartido;
    }

    public Integer getIdAficionado() {
        return idAficionado;
    }

    public void setIdAficionado(Integer idAficionado) {
        this.idAficionado = idAficionado;
    }
}