package dao;

import config.DatabaseConfig;
import modelo.Empleado;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpleadoDAO {

    // CRUD mínimo (solo mostrar obtenerTodos para ejemplo)
    public List<Empleado> obtenerTodos() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleados";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("salario"),
                        rs.getString("departamento"),
                        rs.getBoolean("activo")
                );
                empleados.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return empleados;
    }

    // Llamada al procedimiento incrementar_salario
    public BigDecimal incrementarSalario(int idEmpleado, BigDecimal incremento) {
        String sql = "{call incrementar_salario(?, ?, ?)}";
        try (Connection conn = DatabaseConfig.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, idEmpleado);
            cstmt.setBigDecimal(2, incremento);
            cstmt.registerOutParameter(3, Types.DECIMAL);

            cstmt.execute();

            return cstmt.getBigDecimal(3);

        } catch (SQLException e) {
            e.printStackTrace();
            return BigDecimal.valueOf(-1);
        }
    }
}
