class A{
    int x=10;
    void abc() {
        System.out.println("abc method");
    }
}
class B{
    int y=20;
    void def() {
        System.out.println("def method");
    }
}
class C{
    int z=20;
    void ghi() {
        System.out.println("ghi method");
    }
}
class D{
    public static void main(String[] args) {
        A obj1=new A(0);
        B obj2=new B(0);
        C obj3=new C(0);
        System.out.println(obj1.x);
        System.out.println(obj2.y);
        System.out.println(obj3.z);
        obj1.abc();
        obj2.def();
        obj3.ghi();
    }
}
