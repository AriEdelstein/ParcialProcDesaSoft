package builderUade;

public class Alumno {
    // Campos obligatorios (inmutables)
    private final String nombre;
    private final String apellido;
    private final String dni;
    private final int legajo;
    private final Carrera carrera;

    // Campos opcionales
    private String genero;
    private String nacionalidad;

    // Constructor privado, solo accesible desde el Builder
    Alumno(String nombre, String apellido, String dni, int legajo, Carrera carrera,
           String genero, String nacionalidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.legajo = legajo;
        this.carrera = carrera;
        this.genero = genero;
        this.nacionalidad = nacionalidad;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
    public int getLegajo() { return legajo; }
    public String getCarrera() { return carrera.getNombre(); }
    public String getGenero() { return genero; }
    public String getNacionalidad() { return nacionalidad; }

    // Setters SOLO para los opcionales
    public void setGenero(String genero) { this.genero = genero; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
}

