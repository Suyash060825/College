interface A{
    int x=10;
    void abc();
}
class B implements A{
    B() {
        System.out.println("B constructor");
    }
    int y=20;
    @Override
    public void abc() {
        System.out.println("Overriden method abc");
    }
    void def() {
        System.out.println("def method");
    }
}
class C extends B{
    C() {
        System.out.println("C constructor");
    }
    int z=20;
    void ghi() {
        System.out.println("ghi method");
    }
}
class interface1{
    public static void main(String[] args) {
        B o2=new B();
        C o3=new C();
        System.out.println(o2.y);
        System.out.println(o3.z);
        System.out.println(o2.x);
        o2.def();
        o3.ghi();
        o2.abc();
        o2.abc();
    }
}