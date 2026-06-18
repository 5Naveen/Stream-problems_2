@FunctionalInterface
public interface  Naveen {
    Void run();
    static void run1(){
        System.out.println("running");
    }
    default void run2(){
        System.out.println("not running");
    }

    public static void main(String[] args) {
        Naveen.run1();
    }

}
class Naveen2 implements Naveen{

    @Override
    public Void run() {
        return null;
    }

    @Override
    public void run2() {
        Naveen.super.run2();
    }

    public static void main(String[] args) {
        Naveen.run1();
        Naveen2 naveen2=new Naveen2();
        naveen2.run();
        naveen2.run2();
//        Naveen.run1();
    }
}
