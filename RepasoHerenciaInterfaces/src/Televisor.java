public class Televisor extends DispositivoBase {
    private int canalActual;

    public void cambiarCanal(int canal) {
        if (estaEncendido) {
            canalActual = canal;
            System.out.println("Cambiando al canal: " + canalActual);
        } else {
            System.out.println("No se puede cambiar de canal. El televisor está apagado.");
        }
    }
}
