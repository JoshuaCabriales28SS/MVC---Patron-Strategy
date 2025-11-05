import interfaces.AggresiveBehaviour;
import interfaces.NormalBehaviour;

public class App {
    public static void main(String[] args) throws Exception {
        Robot mazingerZ = new Robot();
        Robot robocop = new Robot("defensive");
        Robot astroboy = new Robot(new AggresiveBehaviour());
        Robot mecaGodzilla = new Robot(new NormalBehaviour());

        mazingerZ.move();
        robocop.move();
        astroboy.move();
        mecaGodzilla.move();
    }
}
