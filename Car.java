public class Car {
    Engine engine ;
    
    public Car(EngineType type){
        this.engine.Type = type;
        this.engine.speed = 0;
    }
    
    public void start() {
        if (engine.speed==0)
        engine.increase();
    }
    
    public void stop(){
        if(engine.speed!=0){
           engine.speed =0;
        }
        System.out.println("Car stops ");
    }
    
    public void accelerate(){
        
        if (engine.Type == EngineType.Hybrid) {

        engine.speed += 20;

        if (engine.speed < 50) {
            System.out.println("Electric engine working. Speed: " + engine.speed);
        } else {
            System.out.println("Gas engine working. Speed: " + engine.speed);
        }

    } else if (engine.Type == EngineType.Gas) {
        engine.speed += 20;
        System.out.println("Gas engine working. Speed: " + engine.speed);

    } else if (engine.Type == EngineType.Electric) {
        engine.speed += 20;
        System.out.println("Electric engine working. Speed: " + engine.speed);
    }
    
    }
    
    public void brake(){
                if (engine.speed!=200&& engine.speed>0)
        
                 engine.speed=engine.speed-20;
        
    }
    
}