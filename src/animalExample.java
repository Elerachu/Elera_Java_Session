interface Animal2 {
    void sound();
}
interface Pet {
    void play();
}

class Dog2 implements Animal2,Pet {              // one interface
    public void sound() { System.out.println("Woof"); }
    public void play()  { System.out.println("Dog plays with Stick"); }

}

class Cat2 implements Animal2, Pet {         // two interfaces
    public void sound() { System.out.println("Meow"); }
    public void play()  { System.out.println("Cat plays with yarn"); }
}

public class animalExample {
    public static void main(String[] args) {
        Dog2 d = new Dog2();
        d.sound();
        d.play();

        Cat2 c = new Cat2();
        c.sound();
        c.play();
    }
}
