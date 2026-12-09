package app.utl.proyecto_mundial_2026.entity;

public class PartidoArbitroEntity {
    private Integer idPartidoArbitro;
    private Integer idPartido;
    private Integer idArbitro;
    private String rolDesempenado;

    public PartidoArbitroEntity() {
    }

    public PartidoArbitroEntity(Integer idPartidoArbitro, Integer idPartido, Integer idArbitro, String rolDesempenado) {
        this.idPartidoArbitro = idPartidoArbitro;
        this.idPartido = idPartido;
        this.idArbitro = idArbitro;
        this.rolDesempenado = rolDesempenado;
    }

    public Integer getIdPartidoArbitro() {
        return idPartidoArbitro;
    }

    public void setIdPartidoArbitro(Integer idPartidoArbitro) {
        this.idPartidoArbitro = idPartidoArbitro;
    }

    public Integer getIdPartido() {
        return idPartido;
    }

    public void setIdPartido(Integer idPartido) {
        this.idPartido = idPartido;
    }

    public Integer getIdArbitro() {
        return idArbitro;
    }

    public void setIdArbitro(Integer idArbitro) {
        this.idArbitro = idArbitro;
    }

    public String getRolDesempenado() {
        return rolDesempenado;
    }

    public void setRolDesempenado(String rolDesempenado) {
        this.rolDesempenado = rolDesempenado;
    }
}