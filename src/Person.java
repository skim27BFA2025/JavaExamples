public class Person {
    String name;
    String email;
    String phone;

    public Person(String sName,String sEmail,String sPhone)
    {
        name=sName;
        email=sEmail;
        phone=sPhone;

    }

    public void print()
    {
        System.out.println("Name: " + name +  " Email: " + email + " Phone: "+ phone );
    }
    public static void main (String[] args)
    {
        Person p1=new Person("Jacqueline","skim27@bfacademy.de","12345676");
        Person p2=new Person("Mr.Olson","peter.olson@bfacademy.de","344565234");
        p1.print();
        p2.print();

    }
}
