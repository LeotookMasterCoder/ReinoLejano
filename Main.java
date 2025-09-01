public class Main {
    public static void main(String[] args) {
        Personajes TipoPersonajeGojo = new Personajes();
        TipoPersonajeGojo.setNombre("Gojo ");
        TipoPersonajeGojo.setFuerza(400);
        TipoPersonajeGojo.setInteligencia(400);
        TipoPersonajeGojo.setHabilidades("Ojo de agúila ");

        Personajes TipoPersonajeSubaru = new Personajes();
        TipoPersonajeSubaru.setNombre("Subaru ");
        TipoPersonajeSubaru.setFuerza(200);
        TipoPersonajeSubaru.setInteligencia(100 );
        TipoPersonajeSubaru.setHabilidades("Inmortal ");

        Personajes TipoPersonajeKirito = new Personajes();
        TipoPersonajeKirito.setNombre("Kazuta Kirigaya (Kirito) ");
        TipoPersonajeKirito.setFuerza(350);
        TipoPersonajeKirito.setInteligencia(500);
        TipoPersonajeKirito.setHabilidades("Espadachin");

        Reglas reglaestrictaGojo = new Reglas();
        reglaestrictaGojo.setNombre("Gojo: ");
        reglaestrictaGojo.setAño_nacimiento(1997);
        reglaestrictaGojo.setId(302);
        reglaestrictaGojo.setMiembros_familia("Padre, 2 hermanas y 4 primos ");

        Reglas reglaestrictaSubaru = new Reglas();
        reglaestrictaSubaru.setNombre("Subaru: ");
        reglaestrictaSubaru.setAño_nacimiento(2002);
        reglaestrictaSubaru.setId(102);
        reglaestrictaSubaru.setMiembros_familia("Una novia llamada emilia ");

        Reglas reglaestrictaKirito = new Reglas();
        reglaestrictaKirito.setNombre("Kazuta Kirigaya (Kirito) ");
        reglaestrictaKirito.setAño_nacimiento(1999);
        reglaestrictaKirito.setId(300);
        reglaestrictaKirito.setMiembros_familia("Una novia llamada Azuna y su Madre y Padre ");
        TipoPersonajeKirito.rasgos();

        TipoPersonajeSubaru.mostrarInformacion();
        TipoPersonajeGojo.mostrarInformacion();
        TipoPersonajeKirito.mostrarInformacion();
        reglaestrictaGojo.mostrarInformacion();
        reglaestrictaSubaru.mostrarInformacion();
        reglaestrictaKirito.mostrarInformacion();

    }
}