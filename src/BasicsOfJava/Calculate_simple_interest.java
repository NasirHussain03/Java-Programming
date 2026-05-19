package BasicsOfJava;

public class Calculate_simple_interest {
    public static void main(String[] args) {
        double principle, rate, time, SimpleInterest;
        principle=1000;
        rate= 20;
        time = 3;
        SimpleInterest = (principle * rate * time)/100;
        System.out.println(SimpleInterest);
    }
}
