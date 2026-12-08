package app.utl.proyecto_mundial_2026.Entities;

public class JugadorEntity {
    private Integer idJugador;
    private String nombre;
    private Integer dorsal;
    private String posicion;
    private Integer idSeleccion;

    public JugadorEntity() {}

    public JugadorEntity(Integer idJugador, String nombre, Integer dorsal, String posicion, Integer idSeleccion) {
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.idSeleccion = idSeleccion;
    }

    public Integer getIdJugador() { return idJugador; }
    public void setIdJugador(Integer idJugador) { this.idJugador = idJugador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getDorsal() { return dorsal; }
    public void setDorsal(Integer dorsal) { this.dorsal = dorsal; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public Integer getIdSeleccion() { return idSeleccion; }
    public void setIdSeleccion(Integer idSeleccion) { this.idSeleccion = idSeleccion; }
}
