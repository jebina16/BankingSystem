interface vechile{
    void start();
    void stop();
}
class car implements vechile{
    @Override
    public void start(){
        System.out.println("Car starts");
    }
    @Override
    public void stop(){
        System.out.println("car stops");
    }
}
class bike implements vechile{
    @Override
    public void start(){
        System.out.println("Bike starts");
    }
    @Override
    public void stop(){
        System.out.println("Bike stops");
    }
}
public class inter {
    public static void main(String[]args){
        vechile v;
        v=new car();
        v.start();
        v.stop();
        v=new bike();
        v.start();
        v.stop();
    }
}
