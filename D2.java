class A{
    A() {
        System.out.println("A constructor");
    }
    int x=10;
    void abc() {
        System.out.println("abc method");
    }
}
class B{
    B() {
        System.out.println("B constructor");
    }
    int y=20;
    void def() {
        System.out.println("def method");
    }
}
class C{
    C() {
        System.out.println("C constructor");
    }
    int z=20;
    void ghi() {
        System.out.println("ghi method");
    }
}
class D2{
    public static void main(String[] args) {
        A o1=new A();
        B o2=new B();
        C o3=new C();
        System.out.println(o1.x);
        System.out.println(o2.y);
        System.out.println(o3.z);
        o1.abc();
        o2.def();
        o3.ghi();
    }
}