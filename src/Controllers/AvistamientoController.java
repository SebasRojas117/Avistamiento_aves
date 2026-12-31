package Controllers;

import java.util.List;
import Models.Avistamiento;
import Services.AvistamientoService;
import java.time.LocalDate;

public class AvistamientoController {

    private AvistamientoService service;

    public AvistamientoController() {
        this.service = new AvistamientoService();
    }

    public boolean Registrar(int idAvis, String nombreEspecie, String ubicacion, LocalDate fecha, String nomInvestigador, int cantAves) {
        Avistamiento avistamiento = new Avistamiento(idAvis, nombreEspecie, ubicacion, fecha, nomInvestigador, cantAves);
        return this.service.Registrar(avistamiento);
    }

    public List<Avistamiento> listar() {
        return service.Listar();
    }

    public Avistamiento consultarPorId(int idAvis) {
        return this.service.ConsultarPorId(idAvis);
    }

    public boolean Actualizar(Avistamiento avistamiento) {
        return this.service.Actualizar(avistamiento);
    }

    public boolean Eliminar(int idAvis) {
        return this.service.Eliminar(idAvis);
    }

    public int CalcularTotalAves() {
        return this.service.CalcularTotalAves();
    }
}
