package app.utl.proyecto_mundial_2026.entity;

import java.time.LocalDateTime;

public class PartidoEntity {
    private Integer idPartido;
    private Integer idFase;
    private Integer idEstadio;
    private Integer idSeleccionLocal;
    private Integer idSeleccionVisitante;
    private Integer idSeleccionGanadora;
    private LocalDateTime fechaHora;
    private String resultado;

    public PartidoEntity() {
    }

    public PartidoEntity(Integer idPartido, Integer idFase, Integer idEstadio, Integer idSeleccionLocal,
                         Integer idSeleccionVisitante, Integer idSeleccionGanadora, LocalDateTime fechaHora,
                         String resultado) {
        this.idPartido = idPartido;
        this.idFase = idFase;
        this.idEstadio = idEstadio;
        this.idSeleccionLocal = idSeleccionLocal;
        this.idSeleccionVisitante = idSeleccionVisitante;
        this.idSeleccionGanadora = idSeleccionGanadora;
        this.fechaHora = fechaHora;
        this.resultado = resultado;
    }

    public Integer getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(Integer idPartido) {
        this.idPartido = idPartido;
    }

    public Integer getIdFase() {
        return idFase;
    }

    public void setIdFase(Integer idFase) {
        this.idFase = idFase;
    }

    public Integer getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(Integer idEstadio) {
        this.idEstadio = idEstadio;
    }

    public Integer getIdSeleccionLocal() {
        return idSeleccionLocal;
    }

    public void setIdSeleccionLocal(Integer idSeleccionLocal) {
        this.idSeleccionLocal = idSeleccionLocal;
    }

    public Integer getIdSeleccionVisitante() {
        return idSeleccionVisitante;
    }

    public void setIdSeleccionVisitante(Integer idSeleccionVisitante) {
        this.idSeleccionVisitante = idSeleccionVisitante;
    }

    public Integer getIdSeleccionGanadora() {
        return idSeleccionGanadora;
    }

    public void setIdSeleccionGanadora(Integer idSeleccionGanadora) {
        this.idSeleccionGanadora = idSeleccionGanadora;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }
}