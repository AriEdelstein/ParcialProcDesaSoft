package builderUade;

import java.util.HashSet;

public class Universidad {
    HashSet<Carrera> carreras = new HashSet<>();
    HashSet<Alumno> alumnos = new HashSet<>();

    public Universidad(HashSet<Carrera> carreras, HashSet<Alumno> alumnos) {
        this.carreras = carreras;
        this.alumnos = alumnos;
    }
}
