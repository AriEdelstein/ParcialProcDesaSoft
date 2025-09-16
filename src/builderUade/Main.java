package builderUade;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Universidad uade = new Universidad(new HashSet<>(), new HashSet<>());

        Carrera licSist = new Carrera("Lic. Sistemas", new HashSet<>());
        uade.carreras.add(licSist);

        licSist.materias.add(new Materia(1, "Matematica"));
        licSist.materias.add(new Materia(2, "Algebra"));

        // Alumno creado con Builder (obligatorios + opcionales)
        Alumno ari = new AlumnoBuilder()
                .nombre("Ari")
                .genero("Masculino")
                //.nacionalidad("Argentina")
                .build();

        // Mostrar datos
        System.out.println(ari.getNombre());       // Ari
        System.out.println(ari.getApellido());     // Edelstein
        System.out.println(ari.getDni());          // 12345678
        System.out.println(ari.getLegajo());       // 1169425
        System.out.println(ari.getCarrera());       // 1
        System.out.println(ari.getGenero());       // Masculino
        System.out.println(ari.getNacionalidad()); // Argentina
    }
}
