package Repositories;

import DB.Database;
import Models.Avistamiento;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AvistamientoRepository {

    private Avistamiento construir(ResultSet rs) throws SQLException {
        return new Avistamiento(
                rs.getInt("idAvis"),
                rs.getString("nombreEspecie"),
                rs.getString("ubicacion"),
                rs.getDate("fecha").toLocalDate(),
                rs.getString("nomInvestigador"),
                rs.getInt("cantAves")
        );
    }

    public List<Avistamiento> Consultar() {
        List<Avistamiento> lista = new ArrayList<>();
        Connection conexion = Database.conectar();
        if (conexion == null) {
            return lista;
        }
        String sql = "SELECT * FROM avistamientos";
        try (PreparedStatement stmt = conexion.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(construir(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar avistamiento: " + e.getMessage());
        } finally {
            Database.desconectar(conexion);
        }
        return lista;
    }

    public boolean Registrar(Avistamiento avistamiento) {
        Connection conexion = Database.conectar();
        if (conexion == null) {
            return false;
        }

        String sql = "INSERT INTO avistamientos "
                + "(idAvis, nombreEspecie, ubicacion, fecha, nomInvestigador, cantAves, tipoAvis) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, avistamiento.getIdAvis());
            stmt.setString(2, avistamiento.getNombreEspecie());
            stmt.setString(3, avistamiento.getUbicacion());
            stmt.setDate(4, Date.valueOf(avistamiento.getFecha()));
            stmt.setString(5, avistamiento.getNomInvestigador());
            stmt.setInt(6, avistamiento.getCantAves());
            stmt.setString(7, "TERRESTRE");

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al registrar el avistamiento: " + e.getMessage());
            return false;
        } finally {
            Database.desconectar(conexion);
        }
    }

    public boolean Actualizar(Avistamiento avistamiento) {
        Connection conexion = Database.conectar();
        if (conexion == null) {
            return false;
        }
        String sql = "UPDATE avistamientos SET nombreEspecie = ?, ubicacion = ?, fecha = ?, "
                + "nomInvestigador = ?, cantAves = ? WHERE idAvis = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, avistamiento.getNombreEspecie());
            stmt.setString(2, avistamiento.getUbicacion());
            stmt.setDate(3, Date.valueOf(avistamiento.getFecha()));
            stmt.setString(4, avistamiento.getNomInvestigador());
            stmt.setInt(5, avistamiento.getCantAves());
            stmt.setInt(6, avistamiento.getIdAvis());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar el avistamiento: " + e.getMessage());
            return false;
        } finally {
            Database.desconectar(conexion);
        }
    }

    public boolean Eliminar(int idAvis) {
        Connection conexion = Database.conectar();
        if (conexion == null) {
            return false;
        }

        String sql = "delete from avistamientos where idAvis = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAvis);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al borrar el avistamiento: " + e.getMessage());
            return false;
        } finally {
            Database.desconectar(conexion);
        }
    }

    public Avistamiento ConsultarPorId(int idAvis) {
        Connection conexion = Database.conectar();
        if (conexion == null) {
            return null;
        }
        String sql = "SELECT * FROM avistamientos WHERE idAvis = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setInt(1, idAvis);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return construir(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar avistamiento: " + e.getMessage());
        } finally {
            Database.desconectar(conexion);
        }
        return null;
    }
}
