class Parent {
    public void sayHello(){
        System.out.println("Hello from Parents");
    }
}

class Child extends Parent {
    @Override
    public void sayHello(){
        System.out.println("Hello from Child");
    }
}

class Main{
    public static void main(String[] args) {
        Parent p = new Child(); 
        p.sayHello();
    }
}