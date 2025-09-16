package builderUade;

import java.util.HashSet;

public class Carrera {
    private String nombre;
    HashSet<Materia> materias = new HashSet<>();

    public Carrera(String nombre, HashSet<Materia> materias) {
        this.nombre = nombre;
        this.materias = materias;
    }

    public String getNombre() {
        return nombre;
    }
}
