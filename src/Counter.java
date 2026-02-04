public class Counter {

    private int value;

    public Counter(int v)
    {
        value = v;
    }

    public int getValue()
    {
        return value;
    }

    public void increment()
    {
        value ++;
    }

    public String toString()
    {
        return "Counter = " + value;
    }

    public static void addOne(Counter c)
    {
        c.increment();
    }

    public static Counter makeCounter(int start)
    {
       return new Counter(start);
    }
    public static void main(String[] args)
    {
        Counter count = new Counter(1);
        System.out.println(count.getValue());
        Counter.addOne(count);
        // count.increment();
        System.out.println(count.getValue());
        //System.out.println(count);
        Counter c2 = Counter.makeCounter (17);
        System.out.println(c2);
    }
}
