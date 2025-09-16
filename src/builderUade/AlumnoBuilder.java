package builderUade;

public class AlumnoBuilder {
    private String nombre;
    private String apellido;
    private String dni;
    private int legajo;
    private Carrera carrera;
    private String genero;
    private String nacionalidad;

    public AlumnoBuilder nombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser vacío");
        }
        this.nombre = nombre;
        return this;
    }

    public AlumnoBuilder apellido(String apellido) {
        if (apellido == null || apellido.isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede ser vacío");
        }
        this.apellido = apellido;
        return this;
    }

    public AlumnoBuilder dni(String dni) {
        if (dni == null || dni.isEmpty()) {
            throw new IllegalArgumentException("El DNI no puede ser vacío");
        }
        this.dni = dni;
        return this;
    }

    public AlumnoBuilder legajo(int legajo) {
        if (legajo <= 0) {
            throw new IllegalArgumentException("El legajo debe ser mayor que cero");
        }
        this.legajo = legajo;
        return this;
    }

    public AlumnoBuilder carrera(Carrera carrera) {
        if (carrera == null) {
            throw new IllegalArgumentException("La carrera no puede ser nula");
        }
        this.carrera = carrera;
        return this;
    }

    public AlumnoBuilder genero(String genero) {
        this.genero = genero;
        return this;
    }

    public AlumnoBuilder nacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
        return this;
    }

    // Crea el Alumno final
    public Alumno build() {
        if (nombre == null || apellido == null || dni == null || legajo == 0 || carrera == null) {
            throw new IllegalStateException("Faltan datos obligatorios para crear el Alumno");
        }
        return new Alumno(nombre, apellido, dni, legajo, carrera, genero, nacionalidad);
    }

}
