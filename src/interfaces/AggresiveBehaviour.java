package interfaces;

public class AggresiveBehaviour implements IBehaviour {
    @Override
    public void moveCommand() {
        System.out.println("Se realizaron movimientos agresivos...");
    }
}
