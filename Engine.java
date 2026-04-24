public class Engine {
    EngineType Type; 
    int speed ;
    
    public Engine(EngineType Type, int speed ){
        this.Type=Type;
        this.speed=speed;
    }
    
    public void increase() {
        System.out.println("speed is : "+ this.speed);
        speed++;
    }
    
    public void decrease() {
         System.out.println("speed is : "+ this.speed);
        speed--;
    }
}
