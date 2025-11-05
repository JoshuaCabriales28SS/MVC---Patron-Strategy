package interfaces;

public class NormalBehaviour implements IBehaviour {
    @Override
    public void moveCommand() {
        System.out.println("Se realizaron movimientos normales...");
    }
}
