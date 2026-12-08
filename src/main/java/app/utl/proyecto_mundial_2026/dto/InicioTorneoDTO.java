package app.utl.proyecto_mundial_2026.dto;

import java.util.List;

public class InicioTorneoDTO {

    private Integer idEstadio;
    private List<Integer> selecciones;

    public Integer getIdEstadio() {
        return idEstadio;
    }

    public void setIdEstadio(Integer idEstadio) {
        this.idEstadio = idEstadio;
    }

    public List<Integer> getSelecciones() {
        return selecciones;
    }

    public void setSelecciones(List<Integer> selecciones) {
        this.selecciones = selecciones;
    }
}