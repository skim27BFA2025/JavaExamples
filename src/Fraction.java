public class Fraction {
    private int num;
    private int denominator;

    public Fraction(int num,int denominator)
























    {
        this.num=num;
        this.denominator=denominator;
        //System.out.println(this);
    }

    public String toString()
    {
        return num + "/" + denominator;
    }

    public int getNum()
    {
        return num;
    }

    public int getDeno()
    {
        return denominator;
    }

    public static Fraction multiply(Fraction f1,Fraction f2)
    {
        return new Fraction(f1.getNum() * f2.getNum(),f1.getDeno() * f2.getDeno());
    }

    public Fraction multiply(Fraction otherFrac)
    {
        return multiply(this,otherFrac);
    }



    public static void main(String[] args)
    {
        Fraction f1 = new Fraction(2,3);
        System.out.println(f1.toString());
        Fraction f2 = new Fraction(4,5);
        System.out.println(f2.toString());
        System.out.println(f1.multiply(f2));
        //System.out.println(Fraction.multiply(f1,f2));

    }
}
