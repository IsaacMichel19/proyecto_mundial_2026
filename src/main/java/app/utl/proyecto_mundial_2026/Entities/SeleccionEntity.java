package app.utl.proyecto_mundial_2026.Entities;

public class SeleccionEntity {
    private Integer idSeleccion;
    private String nombre;
    private String confederacion;
    private Integer rankingFifa;
    private String estadoTorneo;

    public SeleccionEntity() {}

    public SeleccionEntity(Integer idSeleccion, String nombre, String confederacion, Integer rankingFifa, String estadoTorneo) {
        this.idSeleccion = idSeleccion;
        this.nombre = nombre;
        this.confederacion = confederacion;
        this.rankingFifa = rankingFifa;
        this.estadoTorneo = estadoTorneo;
    }

    public Integer getIdSeleccion() { return idSeleccion; }
    public void setIdSeleccion(Integer idSeleccion) { this.idSeleccion = idSeleccion; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getConfederacion() { return confederacion; }
    public void setConfederacion(String confederacion) { this.confederacion = confederacion; }

    public Integer getRankingFifa() { return rankingFifa; }
    public void setRankingFifa(Integer rankingFifa) { this.rankingFifa = rankingFifa; }

    public String getEstadoTorneo() { return estadoTorneo; }
    public void setEstadoTorneo(String estadoTorneo) { this.estadoTorneo = estadoTorneo; }
}
