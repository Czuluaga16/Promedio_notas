package clases;

import java.util.HashMap;
import entidades.Estudiante;

public class ModeloDatos {

    HashMap<String, Estudiante> estudiantesMap;

    public ModeloDatos() {
        estudiantesMap = new HashMap<String, Estudiante>();
    }

    public String registrarEstudiante(Estudiante est) {
        if (!estudiantesMap.containsKey(est.getDocumento())) {
            estudiantesMap.put(est.getDocumento(), est);
            return "ok";
        } else {
            return "Estudiante con ese documento ya existe";
        }
    }

    public Estudiante consultaEstudiante(String documento) {
        Estudiante estTemporal = null;
        if (estudiantesMap.containsKey(documento)) {
            estTemporal = estudiantesMap.get(documento);
        }
        return estTemporal;
    }

    public String eliminarEstudiante(String documento) {
        if (estudiantesMap.containsKey(documento)) {
            estudiantesMap.remove(documento);
            return "ok";
        } else {
            return "No se encontró un estudiante con ese documento";
        }
    }

    public String actualizarEstudiante(Estudiante est) {
        if (estudiantesMap.containsKey(est.getDocumento())) {
            estudiantesMap.put(est.getDocumento(), est);
            return "ok";
        } else {
            return "No se encontró un estudiante con ese documento";
        }
    }

    public String imprimirListaEstudiantes() {
        if (estudiantesMap.isEmpty()) {
            return "No hay estudiantes registrados.";
        }
        String msj = "DATOS ESTUDIANTES\n";
        for (Estudiante estudiante : estudiantesMap.values()) {
            msj += "Doc: "      + estudiante.getDocumento()
                 + " | Nombre: " + estudiante.getNombre()
                 + " | Materia: " + estudiante.getMateria() + "\n";
            msj += "Nota1: "    + estudiante.getNota1()
                 + " | Nota2: " + estudiante.getNota2()
                 + " | Nota3: " + estudiante.getNota3()
                 + " | Promedio: " + String.format("%.2f", estudiante.getPromedio());
            msj += (estudiante.getPromedio() < 3.5 ? "  *** REPROBADO ***" : "  (Aprobado)");
            msj += "\n\n";
        }
        return msj;
    }
}
