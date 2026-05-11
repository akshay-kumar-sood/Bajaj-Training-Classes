// Approach : OOPs - Method Overriding

class Parent{

    void show(){
        System.out.println("Parent Method");
    }
}

class Child extends Parent{

    @Override
    void show(){
        System.out.println("Child Method");
    }
}