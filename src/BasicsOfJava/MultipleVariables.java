package BasicsOfJava;

public class MultipleVariables {
    public static void main(String[] args) {
        int x=5, y=8, z=9;
        System.out.print("The value of x is ");
        System.out.println(x);
        System.out.println("The value of y is "+ y);
//        System.out.println(z);
//        System.out.println(y+10);
//        z = x+y;
        System.out.println("The value of z is "+z);
        System.out.println(x+y+z);
        System.out.println(""+x+y+z);
        System.out.println(x+y+""+z);
    }
}
