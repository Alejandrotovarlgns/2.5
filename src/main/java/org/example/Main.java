package org.example;

import modelo.Empleado;
import dao.EmpleadoDAO;
import service.ProcedimientosService;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();
        ProcedimientosService service = new ProcedimientosService();

        System.out.println("Lista de empleados antes del incremento:");
        List<Empleado> empleadosAntes = empleadoDAO.obtenerTodos();
        empleadosAntes.forEach(System.out::println);

        int idEmpleado = 1;
        BigDecimal incremento = new BigDecimal("200.00");

        BigDecimal nuevoSalario = service.incrementarSalarioEmpleado(idEmpleado, incremento);
        System.out.println("\nNuevo salario del empleado ID " + idEmpleado + ": " + nuevoSalario);

        System.out.println("\nLista de empleados después del incremento:");
        List<Empleado> empleadosDespues = empleadoDAO.obtenerTodos();
        empleadosDespues.forEach(System.out::println);

        // Cerrar pool de conexiones al final
        config.DatabaseConfig.closePool();
    }
}
