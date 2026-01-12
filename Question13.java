class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog says: Bow Wow");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat says: Meow");
    }
}

public class Question13 {
    public static void main(String[] args) {
        Animal a; 

        a = new Dog();
        a.sound(); 

        a = new Cat();
        a.sound(); 
    }
}