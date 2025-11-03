
package Abstraction;


 abstract class Animal {
     
  public abstract void sound();
 }
 class Lion extends Animal{
    
    @Override
    public void sound(){
     System.out.println("A lion's roar is so loud");
    }
 }
 class Tiger extends Animal{
      @Override
    public void sound(){
      System.out.println("Tiger growls");
    }
   }
  public class TestAnimal{
      public static void main(String[] args){
          Animal lion = new Lion();
          lion.sound();
          
          Animal tiger = new Tiger();
          tiger.sound();
          
      }
  }
