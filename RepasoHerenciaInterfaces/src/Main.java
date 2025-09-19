public class Main {
    public static void main(String[] args) {
        Telefono telefono = new Telefono();
        Ordenador ordenador = new Ordenador();
        Televisor televisor = new Televisor();

        telefono.encender();
        ordenador.encender();
        televisor.encender();

        telefono.mostrarEstado();
        ordenador.mostrarEstado();
        televisor.mostrarEstado();

        telefono.realizarLlamada("123456789");
        ordenador.ejecutarPrograma("Visual Studio Code");
        televisor.cambiarCanal(7);

        telefono.apagar();
        ordenador.apagar();
        televisor.apagar();
    }
}
