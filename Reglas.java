public class Reglas {
    private String nombre;
    private int año_nacimiento;
    private int id;
    private String miembros_familia;

    public Reglas() {}
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAño_nacimiento() {
        return año_nacimiento;
    }

    public void setAño_nacimiento(int año_nacimiento) {
        this.año_nacimiento = año_nacimiento;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setMiembros_familia(String miembros_familia) {
        this.miembros_familia = miembros_familia;
    }

    public String getMiembros_familia() {
        return miembros_familia;
    }
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre + "Año de nacimiento: " + año_nacimiento + ", n° id: " + id + ", Miembros de familia: " + miembros_familia);
    }

    }
