class car{
    public void method1(){
        System.out.println ("method1 from car");
    }
    public void method2(){
        System.out.println ("method2 from car");
    }
}

class bike extends car{
    @Override
    public void method1(){
        System.out.println ("method1 from bike");
    }

}
public class intro{
    public static void main(String[] args) {
        car c = new bike();
        c.method2 ();

    }
}
