package app.utl.proyecto_mundial_2026.entity;

public class ArbitroEntity {

    private Integer idArbitro;
    private String nombre;
    private String nacionalidad;
    private String categoria;

    public ArbitroEntity() {
    }

    public ArbitroEntity(Integer idArbitro, String nombre,
                         String nacionalidad, String categoria) {
        this.idArbitro = idArbitro;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.categoria = categoria;
    }

    public Integer getIdArbitro() {
        return idArbitro;
    }

    public void setIdArbitro(Integer idArbitro) {
        this.idArbitro = idArbitro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}