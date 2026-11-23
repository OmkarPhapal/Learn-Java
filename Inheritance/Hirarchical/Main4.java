package Inheritance.Hirarchical;

class Main4 {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        Cow cow = new Cow();

        d.eat();
        d.bark();

        c.eat();
        c.meow();

        cow.eat();
        cow.sound();
    }
}