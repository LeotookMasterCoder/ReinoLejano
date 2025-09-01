public class Personajes {
    private String nombre;
    private int fuerza;
    private int inteligencia;
    private String habilidades;
    private String rasgos;

    public Personajes() {}

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public String getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(String habilidades) {
        this.habilidades = habilidades;
    }
    public String getRasgos() {
        return rasgos;
    }
    public void setRasgos(String rasgos) {
        this.rasgos = rasgos;
    }
    public void rasgos() {
        System.out.println("Todos tienen rasgos comunes.");
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre + "Fuerza: " + fuerza + ", Inteligencia: " + inteligencia + ", Habilidad: " + habilidades );
    }

}