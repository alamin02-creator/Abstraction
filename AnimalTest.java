
package Abstraction;


abstract class Animal {
    public abstract void eat();
    public abstract void sleep();
}
class Lion extends Animal{
    @Override
    public void eat(){
        System.out.println("Lion: primarily eat large prey like zebras, wildebeests, and antelopes");
    }

    @Override
    public void sleep(){
        System.out.println("they typically rest or sleep for 16 to 20 hours a day");
    }
}
class Tiger extends Animal{
    @Override
    public void eat(){
        System.out.println("TIger: favourite meal deer and wild boar");
    }
    @Override
    public void sleep(){
        System.out.println("Tigers typically sleep or rest for 16 to 20 hours a day");
    }
}
class Deer extends Animal{
    @Override
    public void eat(){
        System.out.println("Deer: a deer's favorite food items include nuts and fruits");
    }
    @Override 
    public void sleep(){
        System.out.println("deer rest for about 4 to 6 hours in 24 hours");
    }
}
public class AnimalTest{
    public static void main(String[] args){
        Lion lion = new Lion();
        lion.eat();
        lion.sleep();
        
        Tiger tiger =  new Tiger();
        tiger.eat();
        tiger.sleep();
        
        Deer deer = new Deer();
        deer.eat();
        deer.sleep();
        
    }
}
