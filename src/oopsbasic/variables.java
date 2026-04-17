package oopsbasic;

class Test {
    int marks; // inside of the class and outside of the method - instance veriable
    static String college = "SPPU";
    void display() {
        int x = 10;  // local variable
        System.out.println(x);
    }
}
public class variables {
    public static void main(String[] args) {
        Test t1 = new Test();
        t1.marks=100;
        System.out.println(t1.marks +" object 1 copy");
        Test t2 = new Test();
        t2.marks=200;
        System.out.println(t2.marks +" object 2 copy");

        t1.display();
        }

    }

