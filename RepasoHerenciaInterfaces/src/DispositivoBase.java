public abstract class DispositivoBase implements Dispositivo {
    protected boolean estaEncendido;

    public void encender() {
        if (!estaEncendido) {
            estaEncendido = true;
            System.out.println(this.getClass().getSimpleName() + " encendido.");
        } else {
            System.out.println(this.getClass().getSimpleName() + " ya estaba encendido.");
        }
    }

    public void apagar() {
        if (estaEncendido) {
            estaEncendido = false;
            System.out.println(this.getClass().getSimpleName() + " apagado.");
        } else {
            System.out.println(this.getClass().getSimpleName() + " ya estaba apagado.");
        }
    }

    public void mostrarEstado() {
        if (estaEncendido) {
            System.out.println(this.getClass().getSimpleName() + " está encendido.");
        } else {
            System.out.println(this.getClass().getSimpleName() + " está apagado.");
        }
    }
}
