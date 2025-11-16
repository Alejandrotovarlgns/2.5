package service;

import dao.EmpleadoDAO;

import java.math.BigDecimal;

public class ProcedimientosService {

    private EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    public BigDecimal incrementarSalarioEmpleado(int idEmpleado, BigDecimal incremento) {
        return empleadoDAO.incrementarSalario(idEmpleado, incremento);
    }
}
