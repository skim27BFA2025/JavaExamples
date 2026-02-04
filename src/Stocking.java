public class Stocking {
    private String owner; // belong to a instance of the class
    private int itemCount;
    private int idNum =1000;// id number for a stocking

    private static int stockingCount=0;//static belongs to the class only one

    public Stocking()
    {
        owner="" ;
        itemCount=0;
        stockingCount++;
        idNum+=stockingCount;

    }

    public Stocking (String initOwner ,int initItems)
    {
        owner = initOwner;
        itemCount=initItems;
        stockingCount++;
        idNum+=stockingCount;
    }

    public String getOwner()
    {
        return owner;

    }

    public int getId()
    {
        System.out.println(stockingCount);
        return idNum;
    }

  public static int getStocking()
  {

      return stockingCount;
  }





}
