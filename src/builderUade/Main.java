package builderUade;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Universidad uade = new Universidad(new HashSet<>(), new HashSet<>());

        Carrera ingSist = new Carrera("ing Sistemas", new HashSet<>());
        uade.carreras.add(ingSist);

        ingSist.materias.add(new Materia(1, "Matematica"));
        ingSist.materias.add(new Materia(2, "Algebra"));

        // Crear alumno con builder
        Alumno ari = new AlumnoBuilder()
                .nombre("Ari")
                .apellido("Edelstein")
                .dni("12345678")
                .legajo(1169425)
                .carrera(ingSist)
                .genero("Masculino")
                .nacionalidad("Argentina")
                .build();

        // Mostrar datos
        System.out.println("Alumno: " + ari.getNombre() + " " + ari.getApellido());
        System.out.println("DNI: " + ari.getDni());
        System.out.println("Legajo: " + ari.getLegajo());
        System.out.println("Carrera: " + ari.getCarrera());
        System.out.println("Genero: " + ari.getGenero());
        System.out.println("Nacionalidad: " + ari.getNacionalidad());
    }
}
