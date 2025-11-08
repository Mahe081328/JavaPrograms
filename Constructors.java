public class Constructors {
    int age;
    String name;

    public Constructors(int age, String name){
        this.name = name;
        this.age = age;
    }

    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Age:  " + age);
    }

    public static void main(String[] args) {
        Constructors c = new Constructors(20, "Mahendran");
        c.display();
    }
}
