class Outer {
    int a;
    class Inner {
        void display() {
            System.out.println("Inner class method"+a);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Outer obj1 = new Outer();          // Outer class object
        Outer.Inner obj2 = obj1.new Inner(); // Inner class object

        obj2.display();
    }
}