package compoClub.socios;

import compoClub.niveles.Nivel;

import java.util.HashSet;

public class SocioIndividual implements Socio {
    private final
    String nombre;
    private final Nivel nivel;
    private int puntos;
    private HashSet<Socio> socios;

    public SocioIndividual(String nombre, Nivel nivel, int puntos, HashSet<Socio> socios) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntos = puntos;
        this.socios = socios;
    }
}
