
package Abstraction;


abstract class Person{
    public abstract void eat();
    public abstract void exercise();
}
class Athlete extends Person{
    @Override
    public void eat(){
        System.out.println("Athlete: eating haalthy food and take protein daily");
    }
    @Override
    public void exercise(){
        System.out.println("scheduling exercise at the same time each day");
    }
}
class LazyPerson extends Person{
    @Override
    public void eat(){
        System.out.println("Lazy person: eating unhaalthy food ");
    }
    @Override
    public void exercise(){
        System.out.println("doing exercise not regularly");
    }
}
public class TestPerson {
    public static void main(String[] args){
        Athlete person1 = new Athlete();
        person1.eat();
        person1.exercise();
        
        LazyPerson person2 = new LazyPerson();
        person2.eat();
        person2.exercise();
    }
}
