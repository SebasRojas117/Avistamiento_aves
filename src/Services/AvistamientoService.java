package Services;

import java.util.ArrayList;
import java.util.List;
import Models.Avistamiento;
import Repositories.AvistamientoRepository;

public class AvistamientoService {

    private AvistamientoRepository repository;

    public AvistamientoService() {

        this.repository = new AvistamientoRepository();

    }

    private boolean existe(int getIdAvis) {

        return this.repository.ConsultarPorId(getIdAvis) != null;

    }

    private String validar(Avistamiento a) {

        if (a == null) {
            return "El avistamiento no puede ser nula";
        }

        if (a.getIdAvis() < 0) {
            return "El id no puede ser negativo";
        }

        if (a.getNombreEspecie() == null || a.getNombreEspecie().trim().isEmpty()) {
            return "El nombre de la especie es obligatorio";
        }

        if (a.getNombreEspecie().trim().length() > 50) {
            return "El nombre no puede superar los 50 caracteres";
        }

        if (a.getUbicacion() == null || a.getUbicacion().trim().isEmpty()) {
            return "La ubicacion es obligatoria";
        }

        if (a.getFecha() == null) {
            return "La fecha es obligatoria";
        }

        if (a.getNomInvestigador() == null || a.getNomInvestigador().trim().isEmpty()) {
            return "El investigador es obligatorio";
        }

        if (a.getCantAves() <= 0) {
            return "La cantidad de aves debe ser mayor a cero";
        }

        return null;
    }

    public boolean Registrar(Avistamiento avistamiento) {
        String error = validar(avistamiento);

        if (error == null && this.repository.ConsultarPorId(avistamiento.getIdAvis()) != null) {
            error = "El avistamiento ya fue registrado con este ID";
        }
        if (error != null) {
            System.out.println("No se pudo guardar el avistamiento " + error);

            return false;
        }

        avistamiento.setNombreEspecie(avistamiento.getNombreEspecie().trim());

        boolean ok = this.repository.Registrar(avistamiento);

        if (ok) {
            System.out.println("El tipo de avistamiento se ha guardado ");
        }

        return ok;
    }

    public List<Avistamiento> Listar() {
        return this.repository.Consultar();
    }

    public boolean Actualizar(Avistamiento avistamiento) {
        if (avistamiento == null) {
            throw new IllegalArgumentException("El avistamiento no puede ser nulo.");
        }

        if (!existe(avistamiento.getIdAvis())) {
            throw new IllegalArgumentException("No se puede actualizar: No existe un avistamiento con ese ID.");

        }

        return this.repository.Actualizar(avistamiento);
    }

    public Avistamiento ConsultarPorId(int idAvis) {
        return this.repository.ConsultarPorId(idAvis);
    }

    public boolean Eliminar(int idAvis) {

        if (idAvis <= 0) {
            System.out.println("Error: ID de avistamiento invalido.");
            return false;
        }

        return repository.Eliminar(idAvis);
    }

    public int CalcularTotalAves() {
        int total = 0;

        for (Avistamiento a : repository.Consultar()) {
            total += a.getCantAves();
        }

        return total;
    }
}
