
package activity4;
import java.util.ArrayList;

public class Activity4 {

 
    public static void main(String[] args) {
        ArrayList<Animal> a = new ArrayList();
        Cat c = new Cat();
        Dog f = new Dog();
        /*Activity 4 – Simple inheritance
Create a base class Animal with a method makeSound().

Create two subclasses: Dog and Cat.

Dog prints “Woof”.
Cat prints “Meow”.
In main, store the animals in an ArrayList<Animal> and loop calling makeSound().
*/
        
        a.add(c);
        a.add(f);
        for (Animal e : a){
        System.out.println("animal : "+e.makeSound());
        
        }
        }
    
}
