class Animal {
    void eat() { System.out.println("This animal eats food"); }
}

class Dog extends Animal {          // single
    void bark() { System.out.println("The dog barks"); }
}

class Puppy extends Dog {           // multilevel (Animal -> Dog -> Puppy)
    void weep() { System.out.println("The puppy weeps"); }
}

class Cat extends Animal {          // hierarchical (Cat also extends Animal)
    void meow() { System.out.println("The cat meows"); }
}
public class Main_1 {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();    // inherited from Animal
        p.bark();   // inherited from Dog
        p.weep();   // its own method

        Cat c = new Cat();
        c.eat();    // inherited from Animal
        c.meow();
    }
}
