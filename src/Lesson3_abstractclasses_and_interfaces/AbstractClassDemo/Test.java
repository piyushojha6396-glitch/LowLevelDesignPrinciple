package Lesson3_abstractclasses_and_interfaces.AbstractClassDemo;

interface A{
    default void doSome(){
        System.out.println("Doing something in A");
    }
}

interface B{
    default  void doSome(){
        System.out.println("Doing something in B");
    }
}

class C implements A,B{

    @Override
    public void doSome() {
        B.super.doSome();
    }
}


public class Test {
        public static void main(String[] args) {
            C c = new C();
            c.doSome();
        }
}
