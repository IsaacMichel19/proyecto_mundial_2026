package app.utl.proyecto_mundial_2026.dto;

public class GrupoFaseDTO {
    private Integer idFase;
    private String nombreFase;

    public GrupoFaseDTO() {
    }

    public GrupoFaseDTO(Integer idFase, String nombreFase) {
        this.idFase = idFase;
        this.nombreFase = nombreFase;
    }

    public Integer getIdFase() {
        return idFase;
    }

    public void setIdFase(Integer idFase) {
        this.idFase = idFase;
    }

    public String getNombreFase() {
        return nombreFase;
    }

    public void setNombreFase(String nombreFase) {
        this.nombreFase = nombreFase;
    }
}