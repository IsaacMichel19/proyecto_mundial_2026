package app.utl.proyecto_mundial_2026.Entities;

public class ReporteMedicoEntity {
    private Integer idReporte;
    private String diagnostico;
    private Integer diasBaja;
    private Integer idJugador;

    public ReporteMedicoEntity() {}

    public ReporteMedicoEntity(Integer idReporte, String diagnostico, Integer diasBaja, Integer idJugador) {
        this.idReporte = idReporte;
        this.diagnostico = diagnostico;
        this.diasBaja = diasBaja;
        this.idJugador = idJugador;
    }

    public Integer getIdReporte() { return idReporte; }
    public void setIdReporte(Integer idReporte) { this.idReporte = idReporte; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public Integer getDiasBaja() { return diasBaja; }
    public void setDiasBaja(Integer diasBaja) { this.diasBaja = diasBaja; }

    public Integer getIdJugador() { return idJugador; }
    public void setIdJugador(Integer idJugador) { this.idJugador = idJugador; }
}
