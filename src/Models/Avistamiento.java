package Models;

import java.time.LocalDate;

public class Avistamiento {

    private int idAvis;
    private String nombreEspecie;
    private String ubicacion;
    private LocalDate fecha;
    private String nomInvestigador;
    private int cantAves;

    public Avistamiento(int idAvis, String nombreEspecie, String ubicacion, LocalDate fecha, String nomInvestigador, int cantAves) {
        this.idAvis = idAvis;
        this.nombreEspecie = nombreEspecie;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
        this.nomInvestigador = nomInvestigador;
        this.cantAves = cantAves;
    }

    public int getIdAvis() {
        return idAvis;
    }

    public void setIdAvis(int idAvis) {
        this.idAvis = idAvis;
    }

    public String getNombreEspecie() {
        return nombreEspecie;
    }

    public void setNombreEspecie(String nombreEspecie) {
        this.nombreEspecie = nombreEspecie;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNomInvestigador() {
        return nomInvestigador;
    }

    public void setNomInvestigador(String nomInvestigador) {
        this.nomInvestigador = nomInvestigador;
    }

    public int getCantAves() {
        return cantAves;
    }

    public void setCantAves(int cantAves) {
        this.cantAves = cantAves;
    }

    @Override
    public String toString() {
        return "Avistamiento{" + "idAvis=" + idAvis + ", nombreEspecie=" + nombreEspecie + ", ubicacion=" + ubicacion + ", fecha=" + fecha + ", nomInvestigador=" + nomInvestigador + ", cantAves=" + cantAves + '}';
    }
}
