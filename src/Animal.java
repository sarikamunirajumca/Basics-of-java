public interface Animal {
    void sound();
}
class Dog implements Animal {
    public void sound() {
        System.out.println("The dog barks");
    }
}
class Aaa {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}
