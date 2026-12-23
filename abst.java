abstract class animal{
    abstract  void eat();
    void sound(){
        System.out.println("All animals make sound"); 
            }
}
class dog extends animal{
    void eat(){
        System.out.println("Dog eats meat");
    }
}
class cat extends animal{
    void eat(){
        System.out.println("Cat eats fish");
    }
}
class abst{
    public static void main(String[]args){
        dog d=new dog();
        d.eat();
        d.sound();
        cat c=new cat();
        c.eat();
        c.sound();
    }
}
