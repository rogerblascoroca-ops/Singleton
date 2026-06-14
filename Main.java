public class Main {
    public static void main(String[] args) {
        Configuracion config1 = Configuracion.getInstancia();
        Configuracion config2 = Configuracion.getInstancia();

        System.out.println("Configuracion inicial");
        System.out.println("Idioma: " + config1.getIdioma());
        System.out.println("Tema: " + config1.getTema());

        System.out.println();

        config1.setIdioma("en");
        config1.setTema("oscuro");

        System.out.println("Configuracion modificada");
        System.out.println("Idioma: " + config2.getIdioma());
        System.out.println("Tema: " + config2.getTema());

        System.out.println();

        if (config1 == config2) {
            System.out.println("Es la misma instancia");
        }
    }
}