interface payment{
    void pay(double amount);
}
class Creditcard implements payment{
    @Override
    public void pay(double amount){
        System.out.println("paying "+amount+" via credit card");

    }
}
class DebitCard implements payment{
    @Override
    public void pay(double amount){
        System.out.println("Paying "+amount+" via debit card");
    }
}
class Paypal implements payment{
    @Override
    public void pay(double amount){
        System.out.println("Paying "+amount+" via paypal");
    }
}
class NetBanking implements payment{
    @Override
    public void pay(double amount){
        System.out.println("Paying "+amount+" via net banking");
    }
}
public class polymorphism {
    public static void main(String[] args) {
    payment p;
    p=new Creditcard();
    p.pay(1000);
    p=new DebitCard();
    p.pay(2000);
    p=new Paypal();
    p.pay(3000);
    p=new NetBanking();
    p.pay(4000);
    }
}
