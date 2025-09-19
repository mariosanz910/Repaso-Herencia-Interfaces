public class Ordenador extends DispositivoBase {
    public void ejecutarPrograma(String programa) {
        if (estaEncendido) {
            System.out.println("Ejecutando el programa: " + programa + "...");
        } else {
            System.out.println("No se puede ejecutar programas. El ordenador está apagado.");
        }
    }
}
