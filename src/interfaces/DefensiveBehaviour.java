package interfaces;

public class DefensiveBehaviour implements IBehaviour {
    @Override
    public void moveCommand() {
        System.out.println("Se realizaron movimientos defensivos...");
    }
}
