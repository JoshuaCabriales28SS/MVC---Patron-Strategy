import interfaces.IBehaviour;
import interfaces.NormalBehaviour;
import interfaces.AggresiveBehaviour;
import interfaces.DefensiveBehaviour;

public class Robot {
    private IBehaviour strategy;

    public Robot(){
        this.strategy = new NormalBehaviour();
    }
    public Robot(String strategy){
        switch (strategy) {
            case "normal":
                this.strategy = new NormalBehaviour();
                break;
            case "agressive":
                this.strategy = new AggresiveBehaviour();
                break;
            case "defensive":
                this.strategy = new DefensiveBehaviour();
                break;
        
            default:
                break;
        }
    }

    public Robot(IBehaviour strategy){
        this.strategy = strategy;
    }

    public void move(){
        this.strategy.moveCommand();
    }
}