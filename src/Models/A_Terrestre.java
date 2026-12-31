package Models;

import java.time.LocalDate;

public class A_Terrestre extends Avistamiento {

    private String sitio;

    public A_Terrestre(String sitio, int idAvis, String nombreEspecie, String ubicacion, LocalDate fecha, String nomInvestigador, int cantAves) {
        super(idAvis, nombreEspecie, ubicacion, fecha, nomInvestigador, cantAves);
        this.sitio = sitio;
    }

    public String getSitio() {
        return sitio;
    }

    public void setSitio(String sitio) {
        this.sitio = sitio;
    }

    @Override
    public String toString() {
        return super.toString() + " - Terrestre - Sitio: " + sitio;
    }
}
