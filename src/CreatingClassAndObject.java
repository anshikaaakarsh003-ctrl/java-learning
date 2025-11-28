public class CreatingClassAndObject {
    private int length;
    private int breadth;
    public int area(){
    return  length*breadth ;
    }

    public static void main(String[] args) {
    CreatingClassAndObject c=new CreatingClassAndObject();
    c.length=10;
    c.breadth=20;
        System.out.println(c.area());
    }
}
